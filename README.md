# Лаб 16 — TicketPricing

**Г. Лувсанжал · B242270016**

F.CSA313 Программ хангамжийн чанарын баталгаа ба тест

## Орчин

`java -version` болон `mvn -version`-ийн гаралт. [Бүртгэл](results/versions.txt)

```text
openjdk version "17.0.19" 2026-04-21
OpenJDK Runtime Environment (build 17.0.19+10-1-deb12u2-Debian)
OpenJDK 64-Bit Server VM (build 17.0.19+10-1-deb12u2-Debian, mixed mode, sharing)
Apache Maven 3.9.9
Maven home: /usr/share/maven
Java version: 17.0.19, vendor: Debian, runtime: /usr/lib/jvm/java-17-openjdk-amd64
Default locale: en, platform encoding: UTF-8
OS name: "linux", version: "6.12.117+deb13-amd64", arch: "amd64", family: "unix"
```

## Тестийн дизайн ба CI

[Тест дизайны хүснэгт](test-design.md)-д насны 6 EP анги, өдрийн төрөл ба бүлгийн хэмжээний 5 анги, BVA заагууд болон JUnit-ийн 33 тохиолдлыг тодорхойлсон. Starter-ийн 8 регресс тестийг хамт ажиллуулсан.

| Үе шат | JUnit | Checkstyle | JaCoCo мөрийн хамралт |
|---|---|---|---|
| Starter | 8/8 тэнцсэн | 0 зөрчил | 18/18 (100%) |
| Спецификацийн тест нэмсний дараа | 36/41 тэнцсэн, 5 унасан | 0 зөрчил | Surefire дээр зогссон |
| Гурван алдааг зассаны дараа | 41/41 тэнцсэн | 0 зөрчил | 18/18 (100%) |

Эхлэлийн [Maven гаралт](results/mvn-verify-start.txt), [JaCoCo CSV](results/jacoco-start.csv) болон засварын дараах [Maven гаралт](results/mvn-verify-fixed.txt), [JaCoCo CSV](results/jacoco-fixed.csv)-д хэмжилтүүд бий.

[PR №1](https://github.com/jal0115/lab16/pull/1)-ийн [улаан CI](https://github.com/jal0115/lab16/actions/runs/50608614912), [ногоон CI](https://github.com/jal0115/lab16/actions/runs/50609170363), [мөрийн тайлбартай review](https://github.com/jal0115/lab16/pull/1#pullrequestreview-6429482858). `main` дээр PR болон `build` шалгалт шаардсан. [Шууд push татгалзсан гаралт](results/direct-push-rejected.txt)

## Илэрсэн алдаа

Мөрийн дугаар нь [starter-ийн TicketPricing.java](https://github.com/jal0115/lab16/blob/7cd1701f8fd17cfcf42166c69305db34e4e638c9/src/main/java/mn/edu/must/sqat/TicketPricing.java)-д хамаарна. Assertion-ийн гаралтыг [улаан тестийн бүртгэлээс](results/mvn-test-red.txt) авав.

| № | Starter дахь мөр ба код | Спецификацийн шаардлага | Илрүүлсэн тест ба гаралт | Төрөл |
|---|---|---|---|---|
| 1 | 36-р мөр, `age <= 6` | 0–5 нас үнэгүй, 6 насны үнэ 5000 ₮ | `basePriceAtAgeBoundaries`, `age=6`, `expected: <5000> but was: <0>` | Доод үнийн ангиллын зааг |
| 2 | 42-р мөр, `age > 65` | Ахмадын 4000 ₮ үнэ 65 наснаас эхэлнэ | `basePriceAtAgeBoundaries`, `age=65`, `expected: <4000> but was: <10000>` | Дээд үнийн ангиллын зааг |
| 3 | 55-р мөр, `price = price + price / 20` | Амралтын өдөр суурь үнэд 20% нэмж, дараа нь бүлгийн хөнгөлөлтийг тооцно | `finalPriceWithWeekendSurcharge`, `age=30, groupSize=9`, `expected: <12000> but was: <10500>` | Хувийн тооцоолол |

Гурав дахь алдаа нь 10 хүний бүлгийн хоёр тохиолдолд мөн илэрсэн. 30 настай зорчигчийн үнэ 10 200 ₮ байх ёстой ч 8 925 ₮, 12 настай зорчигчийн үнэ 5 100 ₮ байх ёстой ч 4 462 ₮ гарсан.

## PIT mutation testing

| Үе шат | Үүссэн мутант | Тестээр илэрсэн | Mutation score |
|---|---:|---:|---:|
| [Starter](results/pit-start.txt) | 31 | 23 | 74% |
| [PR №2-ын эхний хэмжилт](results/pit-before.txt) | 32 | 32 | 100% |
| [PR №2-ын цэвэр build дээрх давтан хэмжилт](results/pit-after.txt) | 32 | 32 | 100% |

Заагийн тестүүд 7 нөхцөлийн заагийн мутантыг бүгдийг илрүүлсэн. 5/6, 64/65 нас болон 9/10 хүний бүлгийн хоёр талд өөр үр дүн хүлээсэн нь харьцуулах оператор өөрчлөгдөхөд тестийг унагасан. Амралтын өдрийн яг үнийг шалгасан тестүүд тооцооллын оператор өөрчлөгдөхөд гарсан зөрүүг барьж, арифметикийн 5 мутант бүгд илэрсэн. [PR №2](https://github.com/jal0115/lab16/pull/2)-ын эхний хэмжилтээр амьд мутант үлдээгүй тул ижил тестийг цэвэр build дээр давтаж, 32/32 үр дүнг баталгаажуулсан.

## Ажиллуулах

```bash
mvn -B clean verify
mvn -B test-compile org.pitest:pitest-maven:mutationCoverage
```

`verify` нь Checkstyle, JUnit болон JaCoCo-ийн 80%-ийн мөрийн хамралтын босгыг шалгана. PIT-ийн HTML тайлан `target/pit-reports/index.html`-д үүснэ.

## Дүгнэлт

EP нь үнэ өөрчлөгдөх насны муж бүрийг төлөөлөх оролт сонгоход тусалсан. BVA нь 6 болон 65 насыг оруулснаар үнийн ангиллын хоёр заагийн алдааг шууд илрүүлсэн. Амралтын өдрийн үнийг яг дүнгээр нь шалгахад нэмэгдэл 20%-ийн оронд 5% байгааг тогтоосон. Starter-ийн тестүүд насны ангиллын дундаас утга сонгосон тул 6 болон 65 насыг шалгаагүй. Амралтын өдрийн өмнөх тест үнэ өссөн эсэхийг л шалгасан учраас 5%-ийн өсөлтөөр мөн тэнцсэн. Starter-ийн мөрийн хамралт 100% байсан ч PIT дээр 31 өөрчлөлтөөс найм нь тестээр илрээгүй. JaCoCo ямар мөр ажилласныг, PIT кодын зориудын өөрчлөлтийг тест илрүүлж байгаа эсэхийг хэмжсэн. Тестийн commit-ийг засвараас өмнө CI-д ажиллуулснаар ижил нөхцөлүүд засварын өмнө унаж, дараа нь тэнцсэнийг харуулсан. Ийм урсгалыг бодит төсөлд хэрэглэхдээ шаардлагын заагуудыг эхэлж тодорхойлж, регресс тестээ хамгаалагдсан салбарын merge шалгалтад оруулна.
