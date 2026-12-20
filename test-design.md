# Лаб 16 — TicketPricing-ийн тест дизайн

Хүлээгдэх үнэ болон exception-ийг [TicketPricing-ийн Javadoc](src/main/java/mn/edu/must/sqat/TicketPricing.java)-ийн дагуу тодорхойлов. Үнийг төгрөгөөр илэрхийлэв.

## 1. Equivalence partitioning (EP)

| № | Анги | Муж | Хүлээгдэх үр дүн |
|---|---|---|---|
| E1 | Хүчингүй доод нас | age < 0 | IllegalArgumentException |
| E2 | Багачууд | 0 ≤ age ≤ 5 | 0 |
| E3 | Хүүхэд | 6 ≤ age ≤ 17 | 5000 |
| E4 | Том хүн | 18 ≤ age ≤ 64 | 10000 |
| E5 | Ахмад | 65 ≤ age ≤ 120 | 4000 |
| E6 | Хүчингүй дээд нас | age > 120 | IllegalArgumentException |

| № | Анги | Муж эсвэл утга | Эцсийн үнэд үзүүлэх нөлөө |
|---|---|---|---|
| F1 | Ажлын өдөр | weekend = false | Суурь үнэ хэвээр |
| F2 | Амралтын өдөр | weekend = true | Суурь үнэд 20% нэмнэ |
| F3 | Хүчингүй бүлэг | groupSize < 1 | IllegalArgumentException |
| F4 | Бага бүлэг | 1 ≤ groupSize ≤ 9 | Хөнгөлөлтгүй |
| F5 | Том бүлэг | groupSize ≥ 10 | Нэмэгдлийг тооцсон үнээс 15% хасна |

## 2. Boundary value analysis (BVA)

| Зааг | Тестлэх утгууд | Шалгах өөрчлөлт |
|---|---|---|
| E1 / E2, −1 ба 0 | −2, −1, 0, 1 | Exception → үнэгүй |
| E2 / E3, 5 ба 6 | 4, 5, 6, 7 | Үнэгүй → 5000 |
| E3 / E4, 17 ба 18 | 16, 17, 18, 19 | 5000 → 10000 |
| E4 / E5, 64 ба 65 | 63, 64, 65, 66 | 10000 → 4000 |
| E5 / E6, 120 ба 121 | 119, 120, 121, 122 | 4000 → exception |
| F3 / F4, 0 ба 1 | −1, 0, 1, 2 | Exception → хөнгөлөлтгүй |
| F4 / F5, 9 ба 10 | 8, 9, 10, 11 | Хөнгөлөлтгүй → 15% хөнгөлөлт |
| F1 / F2 | false, true | Өдрийн нэмэгдлийн хоёр төлөвийг бүлгийн заагийн хоёр талд шалгана |

## 3. JUnit тестийн төлөвлөгөө

| ID | Дуудлага | Хүлээгдэх үр дүн | EP/BVA эх |
|---|---|---|---|
| T01 | basePrice(-2) | IllegalArgumentException | E1 |
| T02 | basePrice(-1) | IllegalArgumentException | E1 / E2 |
| T03 | basePrice(0) | 0 | E1 / E2 |
| T04 | basePrice(1) | 0 | E2 |
| T05 | basePrice(4) | 0 | E2 |
| T06 | basePrice(5) | 0 | E2 / E3 |
| T07 | basePrice(6) | 5000 | E2 / E3 |
| T08 | basePrice(7) | 5000 | E3 |
| T09 | basePrice(16) | 5000 | E3 |
| T10 | basePrice(17) | 5000 | E3 / E4 |
| T11 | basePrice(18) | 10000 | E3 / E4 |
| T12 | basePrice(19) | 10000 | E4 |
| T13 | basePrice(63) | 10000 | E4 |
| T14 | basePrice(64) | 10000 | E4 / E5 |
| T15 | basePrice(65) | 4000 | E4 / E5 |
| T16 | basePrice(66) | 4000 | E5 |
| T17 | basePrice(119) | 4000 | E5 |
| T18 | basePrice(120) | 4000 | E5 / E6 |
| T19 | basePrice(121) | IllegalArgumentException | E5 / E6 |
| T20 | basePrice(122) | IllegalArgumentException | E6 |
| T21 | finalPrice(30, false, -1) | IllegalArgumentException | F3 |
| T22 | finalPrice(30, false, 0) | IllegalArgumentException | F3 / F4 |
| T23 | finalPrice(30, false, 1) | 10000 | F1, F3 / F4 |
| T24 | finalPrice(30, false, 2) | 10000 | F1, F4 |
| T25 | finalPrice(30, false, 8) | 10000 | F1, F4 |
| T26 | finalPrice(30, false, 9) | 10000 | F1, F4 / F5 |
| T27 | finalPrice(30, false, 10) | 8500 | F1, F4 / F5 |
| T28 | finalPrice(30, false, 11) | 8500 | F1, F5 |
| T29 | finalPrice(30, true, 9) | 12000 | F2, F4 / F5 |
| T30 | finalPrice(30, true, 10) | 10200 | F2, F4 / F5 |
| T31 | finalPrice(12, true, 10) | 5100 | E3, F2, F5 |
| T32 | finalPrice(3, true, 11) | 0 | E2, F2, F5 |
| T33 | finalPrice(121, false, 1) | IllegalArgumentException | E6, F1, F4 |

T30-д 10000 × 120 / 100 = 12000, дараа нь 12000 × 85 / 100 = 10200. T31-д 5000 × 120 / 100 = 6000, дараа нь 6000 × 85 / 100 = 5100.
