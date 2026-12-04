# Lab 11 — PIT Mutation Testing

## Оюутны мэдээлэл

| Мэдээлэл | Утга |
|---|---|
| Оюутны нэр | Э. Мөнх-Очир |
| Оюутны код | B232270022 |
| GitHub username | Hirito572 |
| Хичээлийн код | F.CSA313 |
| Хичээлийн нэр | Программ хангамжийн чанарын баталгаа ба тест |
| Лабораторийн дугаар | 11 |
| Лабораторийн сэдэв | PIT Mutation Testing |

**Төслийн нэр:** Scholarship Calculator Testing  
**Group ID:** `mn.edu.must.sqat`  
**Artifact ID:** `lab11-pit`  
**Version:** `1.0`


## Хөгжүүлэлтийн орчны хувилбарын бүтэн гаралт

### `java -version`
```text
openjdk version "25.0.2" 2026-01-20
OpenJDK Runtime Environment Homebrew (build 25.0.2)
OpenJDK 64-Bit Server VM Homebrew (build 25.0.2, mixed mode, sharing)
```

### `mvn -version`
```text
Apache Maven 3.9.12 (848fbb4bf2d427b72bdb2471c22fced7ebd9a7a1)
Maven home: /opt/homebrew/Cellar/maven/3.9.12/libexec
Java version: 25.0.2, vendor: Homebrew, runtime: /opt/homebrew/Cellar/openjdk/25.0.2/libexec/openjdk.jdk/Contents/Home
Default locale: en_US, platform encoding: UTF-8
OS name: "mac os x", version: "27.2.1", arch: "aarch64", family: "mac"
```


---

## 1. Лабораторийн зорилго

Энэхүү лабораторийн ажлын зорилго нь PIT Mutation Testing ашиглан JUnit тестийн чанар, үр нөлөөг үнэлэхэд оршино. Эхний шатанд JaCoCo болон PIT ашиглан кодын хамрах хүрээ, мутацийн тестийн үр дүнг хэмжсэн. Дараа нь амьд үлдсэн мутацуудыг шинжилж, тестийн нөхцөл болон assertion-уудыг сайжруулсан.

## 2. Хөгжүүлэлтийн орчин

| Технологи / Орчин | Хувилбар / Мэдээлэл |
|---|---|
| Operating System | macOS 27.2.1 |
| Architecture | Apple Silicon (aarch64) |
| Java Runtime | OpenJDK 25.0.2 |
| Java Compiler Target | Java 17 |
| Apache Maven | 3.9.12 |
| JUnit Jupiter | 5.10.2 |
| Maven Surefire Plugin | 3.2.5 |
| JaCoCo Maven Plugin | 0.8.12 |
| PIT Mutation Testing | 1.16.1 |
| PIT JUnit 5 Plugin | 1.2.1 |
| Version Control | Git |

**Тайлбар:** Хөгжүүлэлтийн орчинд Java 25.0.2 ашигласан боловч `pom.xml` файл дахь `maven.compiler.release` тохиргоо 17 тул төслийн кодыг Java 17 түвшинд compile хийдэг.

## 3. Ашигласан технологи, хэрэгслүүд

- **Java:** `ScholarshipCalculator` классын үндсэн логикийг хэрэгжүүлсэн.
- **Apache Maven 3.9.12:** Dependency, compile, test болон build процессыг удирдсан.
- **JUnit Jupiter 5.10.2:** `@Test`, `assertEquals()`, `assertThrows()` ашиглан тест бичсэн.
- **Maven Surefire Plugin 3.2.5:** Maven test үе шатанд JUnit тестүүдийг ажиллуулсан.
- **JaCoCo 0.8.12:** Line Coverage болон Branch Coverage хэмжсэн.
- **PIT 1.16.1:** Кодод зориудаар mutation үүсгэж, тестүүд тэдгээрийг илрүүлж байгаа эсэхийг шалгасан.
- **PIT JUnit 5 Plugin 1.2.1:** JUnit 5 тестүүдийг PIT-тэй холбосон.

PIT тохиргоонд `STRONGER` mutator group ашигласан.

## 4. Төслийн бүтэц

```text
lab11-pit/
├── pom.xml
├── .gitignore
├── README.md
├── src/
│   ├── main/java/mn/edu/must/sqat/
│   │   └── ScholarshipCalculator.java
│   └── test/java/mn/edu/must/sqat/
│       └── ScholarshipCalculatorTest.java
├── results/
│   ├── jacoco-start.csv
│   ├── mvn-verify-start.txt
│   ├── pit-start.txt
│   ├── pit-B1.txt
│   ├── pit-B2.txt
│   └── mvn-test-manual-mutant.txt
└── screenshots/
    ├── initial/
    └── final/
```

## 5. Системийн тайлбар

Энэхүү лабораторийн ажилд Scholarship Calculator буюу оюутны сурлагын үзүүлэлтэд үндэслэн үсгэн дүн, голч болон тэтгэлгийн хувийг тооцоолох системийг тестэлсэн.

Үндсэн Java класс: `mn.edu.must.sqat.ScholarshipCalculator`

### 5.1 `letterGrade(double score)`

| Оноо | Үсгэн дүн |
|---|---|
| 90–100 | A |
| 80–89.99 | B |
| 70–79.99 | C |
| 60–69.99 | D |
| 0–59.99 | F |

Оноо 0–100 хязгаараас гадуур байвал `IllegalArgumentException` үүсгэнэ.

### 5.2 `gpa(double[] scores)`

| Үсгэн дүн | GPA |
|---|---:|
| A | 4 |
| B | 3 |
| C | 2 |
| D | 1 |
| F | 0 |

`null`, хоосон массив болон хүчинтэй бус оноог шалгаж, оноонуудын GPA дунджийг тооцно.

### 5.3 `scholarship(double gpa, int credits, boolean hasViolation)`

| Нөхцөл | Тэтгэлэг |
|---|---:|
| Сахилгын зөрчилтэй | 0% |
| GPA ≥ 3.8 ба кредит ≥ 15 | 100% |
| GPA ≥ 3.4 ба кредит ≥ 12 | 70% |
| GPA ≥ 3.0 | 50% |
| Бусад тохиолдол | 0% |

GPA 0–4, кредит 0-ээс багагүй байх ёстой. Хязгаараас гадуур утгад `IllegalArgumentException` үүсгэнэ.

## 6. JUnit тестийн хэрэгжилт

Эцсийн B2 хувилбарт `ScholarshipCalculatorTest.java` файл **14 тестийн методтой**. Тестүүд зөв үр дүнг шалгахаас гадна хязгаарын утга, буруу оролт, GPA болон кредитийн босго нөхцөлүүдийг тус тусад нь шалгана.

Хамрагдсан үндсэн тохиолдлууд:
- Үсгэн дүнгийн A/B/C/D/F ангилал болон хязгаарын утгууд
- 0-ээс бага, 100-аас их оноо
- `null`, хоосон массив болон хүчинтэй бус GPA оноо
- Холимог оноонуудын GPA тооцоолол
- Тэтгэлгийн 3.8, 3.4, 3.0 босго
- Кредитийн 15 болон 12 босго
- Сахилгын зөрчилтэй үед 0% олгох
- GPA болон кредитийн буруу оролт

Тестийн хүлээгдэж буй үр дүнг `assertEquals()` болон буруу оролтын exception-ийг `assertThrows()` ашиглан баталгаажуулсан.

## 7. PIT Mutation Testing тохиргоо

| Тохиргоо | Утга |
|---|---|
| Plugin | `pitest-maven` |
| Version | `1.16.1` |
| JUnit 5 Plugin | `pitest-junit5-plugin` |
| JUnit 5 Plugin Version | `1.2.1` |
| Target Classes | `mn.edu.must.sqat.*` |
| Target Tests | `mn.edu.must.sqat.*` |
| Mutator Group | `STRONGER` |

- **Killed:** Тест мутацыг илрүүлж устгасан.
- **Survived:** Тест мутацыг илрүүлж чадаагүй.
- **Mutation Coverage:** PIT-ийн тайланд үүсгэсэн мутацаас хэдэн хувийг устгасныг харуулна.
- **Test strength:** Тестүүдийн мутацыг илрүүлэх чадварыг илэрхийлнэ.

## 8. Туршилтын үр дүн — Initial, B1, B2

Тестийн сайжруулалтыг гурван үе шаттай хэмжсэн. Эхний хувилбарт 6 тестийн метод байсан. B1 шатанд эдгээр тестийн assertion-уудыг сул ерөнхий шалгалтаас яг хүлээгдэж буй үр дүнг шалгадаг болгож сайжруулсан. B2 шатанд нэмэлт boundary болон нөхцөл тусгаарласан тестүүд нэмж, үлдсэн мутацуудыг илрүүлсэн.

| Үзүүлэлт | Initial | B1 | B2 |
|---|---:|---:|---:|
| JUnit test methods | 6 | 6 | 14 |
| Generated mutations | 63 | 63 | 63 |
| Killed mutations | 17 | 45 | 63 |
| Survived mutations | 46 | 18 | 0 |
| Mutation coverage | 27% | 71% | 100% |
| Test strength | Анхны тайлангийн үр дүн | 71% | 100% |
| JaCoCo line coverage | 25/25 (100%) | 25/25 (100%) | 25/25 (100%) |

**Тайлбар:** Initial болон B1-ийн test method тоо тус бүр 6; B2 нь 14 тестийн методтой. B1-ийн үр дүн `results/pit-B1.txt`, B2-ийн үр дүн `results/pit-B2.txt` файлд текст хэлбэрээр хадгалагдсан. B1 болон B2 нь тусдаа Git commit-оор хадгалагдсан.

### 8.1 Үр дүнгийн тайлбар

- Initial үед 63 мутацаас 17-г устгаж, 46 мутац амьд үлдсэн.
- B1 үед assertion-уудыг сайжруулснаар устгасан мутац 45 болж, Mutation Coverage 71%-д хүрсэн.
- B2 үед boundary value болон логик нөхцөлүүдийг тусад нь шалгаснаар 63 мутацыг бүгдийг устгаж, 100%-д хүрсэн.
- Гурван үе шатанд JaCoCo Line Coverage 25/25 буюу 100% хэвээр байсан. Иймээс line coverage дангаараа тестийн чанарыг илэрхийлэхгүй; mutation testing нь тестийн assertion логикийг илүү нарийн үнэлж байгааг харуулна.

## 9. Initial үеийн 46 survived mutation-ийн шинжилгээ

Доорх хүснэгт нь анхны PIT тайлангийн `ScholarshipCalculator.java` файлд амьд үлдсэн 46 мутацыг мөр болон PIT-ийн тайлбараар ангилсан. Нэг мөрөнд ижил төрлийн олон мутац үүссэн тохиолдолд тус бүрийг тусдаа дугаарлав. `Action` нь PIT-ийн өөрчлөлтийн тайлбарыг монголоор товчилсон; `Rationale` нь тухайн өөрчлөлт ямар төрлийн тест шаардахыг тайлбарлана.

| № | Мөр | Mutation | Ангилал | Action | Rationale |
|---:|---:|---|---|---|---|
| 1 | 20 | changed conditional boundary | Boundary | Нөхцөлийн заагийг өөрчлөх | 0 онооны яг зааг болон түүнээс доош утгыг шалгах |
| 2 | 20 | changed conditional boundary | Boundary | Нөхцөлийн заагийг өөрчлөх | 100 онооны яг зааг болон түүнээс дээш утгыг шалгах |
| 3 | 23 | replaced return value with "" | Return value | Үсгэн дүнгийн буцаах утгыг хоосон мөр болгох | 90 онооны ангилалд яг `"A"` буцаж байгааг шалгах |
| 4 | 23 | changed conditional boundary | Boundary | Нөхцөлийн заагийг өөрчлөх | 90 онооны заагийн өмнөх, яг болон дараах утгыг шалгах |
| 5 | 23 | comparison check with true | Conditional | Нөхцөлийн харьцуулалтыг `true` болгох | A ангиллын нөхцөл худал болох тохиолдлыг шалгах |
| 6 | 23 | comparison check with false | Conditional | Нөхцөлийн харьцуулалтыг `false` болгох | A ангиллын нөхцөл үнэн болох тохиолдлыг шалгах |
| 7 | 24 | comparison check with true | Conditional | Нөхцөлийн харьцуулалтыг `true` болгох | B ангиллын өмнөх нөхцөлтэй харилцан үйлчлэлийг шалгах |
| 8 | 24 | changed conditional boundary | Boundary | Нөхцөлийн заагийг өөрчлөх | 80 онооны заагийн орчмын утгуудыг шалгах |
| 9 | 24 | comparison check with false | Conditional | Нөхцөлийн харьцуулалтыг `false` болгох | B ангиллын нөхцөл худал болох тохиолдлыг шалгах |
| 10 | 24 | replaced return value with "" | Return value | Үсгэн дүнгийн буцаах утгыг хоосон мөр болгох | B ангилалд яг `"B"` буцаж байгааг шалгах |
| 11 | 25 | comparison check with true | Conditional | Нөхцөлийн харьцуулалтыг `true` болгох | C ангиллын нөхцөлийг тусгаарлан шалгах |
| 12 | 25 | comparison check with false | Conditional | Нөхцөлийн харьцуулалтыг `false` болгох | C ангиллын нөхцөл худал болох утгыг шалгах |
| 13 | 25 | replaced return value with "" | Return value | Үсгэн дүнгийн буцаах утгыг хоосон мөр болгох | C ангилалд яг `"C"` буцаж байгааг шалгах |
| 14 | 25 | changed conditional boundary | Boundary | Нөхцөлийн заагийг өөрчлөх | 70 онооны заагийн орчмын утгуудыг шалгах |
| 15 | 26 | comparison check with false | Conditional | Нөхцөлийн харьцуулалтыг `false` болгох | D ангиллын нөхцөл худал болох утгыг шалгах |
| 16 | 26 | replaced return value with "" | Return value | Үсгэн дүнгийн буцаах утгыг хоосон мөр болгох | D ангилалд яг `"D"` буцаж байгааг шалгах |
| 17 | 26 | comparison check with true | Conditional | Нөхцөлийн харьцуулалтыг `true` болгох | D ангиллын нөхцөлийг тусгаарлан шалгах |
| 18 | 26 | changed conditional boundary | Boundary | Нөхцөлийн заагийг өөрчлөх | 60 онооны заагийн орчмын утгуудыг шалгах |
| 19 | 27 | replaced return value with "" | Return value | F ангиллын буцаах утгыг хоосон мөр болгох | 0–59.99 мужид `"F"` буцаж байгааг шалгах |
| 20 | 36 | Changed switch default to be first case | Switch | `switch`-ийн default салааллыг эхний case болгох | A/B/C/D/F утгуудын аль нь ч буруу салаалалтад орохгүйг шалгах |
| 21 | 38 | Replaced double addition with subtraction | Arithmetic | GPA нийлбэрийн нэмэх үйлдлийг хасах болгох | Нэгээс олон оноотой GPA-г яг утгаар нь шалгах |
| 22 | 40 | Replaced double addition with subtraction | Arithmetic | GPA нийлбэрийн нэмэх үйлдлийг хасах болгох | Өөр үсгэн дүнгийн хослолтой дундажийг шалгах |
| 23 | 44 | replaced double return with 0.0d | Return value | GPA буцаах утгыг `0.0` болгох | Холимог болон A/B зэрэг онооны бодит GPA-г шалгах |
| 24 | 48 | changed conditional boundary | Boundary | GPA-ийн хүчинтэй хязгаарын заагийг өөрчлөх | GPA 0 болон 4-ийн зааг, хязгаараас гадуурх утгыг шалгах |
| 25 | 48 | changed conditional boundary | Boundary | Кредитийн хүчинтэй хязгаарын заагийг өөрчлөх | Кредит 0 болон сөрөг утгын заагийг шалгах |
| 26 | 48 | comparison check with true | Conditional | Оролтын шалгалтын харьцуулалтыг `true` болгох | Буруу GPA эсвэл кредит оролт exception үүсгэхийг шалгах |
| 27 | 51 | equality check with false | Conditional | Тэнцүүгийн шалгалтыг `false` болгох | Зөрчилгүй болон зөрчилтэй нөхцөлийн ялгааг шалгах |
| 28 | 51 | equality check with true | Conditional | Тэнцүүгийн шалгалтыг `true` болгох | Зөрчилтэй үед тэтгэлэг 0 болохыг шалгах |
| 29 | 52 | replaced int return with 0 | Return value | 100%-ийн буцаах утгыг 0 болгох | GPA ≥ 3.8, кредит ≥ 15 үед яг 100 буцаж байгааг шалгах |
| 30 | 52 | comparison check with true | Conditional | GPA/кредитийн харьцуулалтыг `true` болгох | GPA босгыг тусад нь шалгах |
| 31 | 52 | comparison check with false | Conditional | GPA/кредитийн харьцуулалтыг `false` болгох | GPA босгоос доогуур үед дараагийн дүрэм зөв ажиллахыг шалгах |
| 32 | 52 | changed conditional boundary | Boundary | GPA босгын заагийг өөрчлөх | GPA 3.8-ийн өмнөх, яг болон дараах утгыг шалгах |
| 33 | 52 | comparison check with false | Conditional | Кредитийн харьцуулалтыг `false` болгох | Кредит 15-ын доод талын утгыг шалгах |
| 34 | 52 | changed conditional boundary | Boundary | Кредитийн босгын заагийг өөрчлөх | 15 кредитийн яг заагийг шалгах |
| 35 | 52 | comparison check with true | Conditional | GPA/кредитийн харьцуулалтыг `true` болгох | Нөхцөлүүдийг тус тусад нь болон хамтад нь шалгах |
| 36 | 53 | comparison check with false | Conditional | GPA/кредитийн харьцуулалтыг `false` болгох | 70%-ийн дүрмийн GPA босгыг шалгах |
| 37 | 53 | changed conditional boundary | Boundary | GPA босгын заагийг өөрчлөх | GPA 3.4-ийн яг заагийг шалгах |
| 38 | 53 | replaced int return with 0 | Return value | 70%-ийн буцаах утгыг 0 болгох | 70%-ийн дүрмийн яг үр дүнг шалгах |
| 39 | 53 | comparison check with true | Conditional | GPA/кредитийн харьцуулалтыг `true` болгох | 12 кредитийн шаардлагыг тусад нь шалгах |
| 40 | 53 | comparison check with true | Conditional | GPA/кредитийн харьцуулалтыг `true` болгох | GPA ба кредитийн хоёр нөхцөлийн хамаарлыг шалгах |
| 41 | 53 | changed conditional boundary | Boundary | Кредитийн босгын заагийг өөрчлөх | 12 кредитийн яг заагийг шалгах |
| 42 | 53 | comparison check with false | Conditional | GPA/кредитийн харьцуулалтыг `false` болгох | GPA эсвэл кредитийн аль нэг босго хангагдаагүйг шалгах |
| 43 | 54 | replaced int return with 0 | Return value | 50%-ийн буцаах утгыг 0 болгох | GPA ≥ 3.0 үед яг 50 буцаж байгааг шалгах |
| 44 | 54 | changed conditional boundary | Boundary | GPA босгын заагийг өөрчлөх | GPA 3.0-ийн яг заагийг шалгах |
| 45 | 54 | comparison check with true | Conditional | GPA харьцуулалтыг `true` болгох | 3.0-аас доош GPA-д 50% олгохгүйг шалгах |
| 46 | 54 | comparison check with false | Conditional | GPA харьцуулалтыг `false` болгох | 3.0 болон түүнээс дээш утгын үр дүнг шалгах |

**Нийт: 46 survived mutation.** Энэ хүснэгт нь анхны PIT тайлангийн мутацийн тоо болон мөрийн хуваарилалтад тулгуурлав. Тайлбарын rationale нь мутацыг илрүүлэхэд шаардлагатай тестийн чиглэлийг илэрхийлнэ.

## 10. Гар аргаар хийсэн мутацийн туршилт

Багшийн шаардлагын дагуу `ScholarshipCalculator.java` файлын тэтгэлгийн 100%-ийн босгыг зориудаар өөрчилж туршсан.

**Эх кодын зөв нөхцөл:**
```java
if (gpa >= 3.8 && credits >= 15) return 100;
```

**Гар аргаар өөрчилсөн mutant:**
```java
if (gpa > 3.8 && credits >= 15) return 100;
```

Энэ өөрчлөлт нь GPA яг 3.8 байх үед 100%-ийн тэтгэлэг олгох ёстой гэсэн шаардлагыг зөрчинө.

Ажиллуулсан команд:
```bash
mvn test > results/mvn-test-manual-mutant.txt 2>&1
```

Үр дүн:
- Нийт тест: 14
- Failure: 1
- Error: 0
- Унасан тест: `ScholarshipCalculatorTest.scholarship_boundaryValues`
- Алдааны мэдээлэл: `expected: <100> but was: <70>`
- Build status: `BUILD FAILURE`

Ингэснээр boundary test нь GPA 3.8-ийн яг зааг дээрх алдаатай өөрчлөлтийг илрүүлсэн. Туршилтын дараа эх кодыг зөв `gpa >= 3.8` нөхцөлд буцааж сэргээж, хэвийн тестийн багцыг дахин ажиллуулсан.

Лог файл: `results/mvn-test-manual-mutant.txt`

### 10.1 Өөрийн тодорхойлсон equivalent mutant

Нэмэлтээр дараах equivalent mutant-ийг авч үзсэн:

```java
if (hasViolation) return 0;
```

дараах хэлбэрт:

```java
if (hasViolation == true) return 0;
```

Java хэлэнд `hasViolation` нь boolean утгатай тул эдгээр хоёр нөхцөл логикийн хувьд ижил. Иймээс энэ өөрчлөлт системийн ажиглагдах үр дүнг өөрчлөхгүй бөгөөд зөв тестийн багц ч үүнийг ялган илрүүлэх боломжгүй. Энэ нь тестийн сул тал биш, харин equivalent mutant-ийн шинж юм.

## 11. AI-аар үүсгэсэн тестийн талаарх дүгнэлт

AI нь тестийн санаа, boundary value болон нэмэлт нөхцөлүүдийг санал болгоход тусалж болно. Гэхдээ AI-аар үүсгэсэн тестийг шууд зөв гэж үзэж болохгүй. Тест бүрийн хүлээгдэж буй үр дүнг системийн шаардлага болон oracle-той тулгаж шалгах шаардлагатай.

Энэ лабораторийн ажлаас харахад зөвхөн кодын мөрийг ажиллуулсан байх нь хангалтгүй. Assertion нь яг зөв утгыг шалгаж байгаа эсэх, GPA болон кредитийн босгыг тус тусад нь шалгасан эсэх, буруу оролтод exception үүсэж байгаа эсэхийг баталгаажуулах хэрэгтэй. Гар мутацийн туршилтаар `gpa >= 3.8` нөхцөлийг `gpa > 3.8` болгон өөрчлөхөд `scholarship_boundaryValues` тест унасан нь boundary test-ийн ач холбогдлыг харуулсан.

Иймээс AI-г тестийн загвар гаргахад туслах хэрэгсэл болгон ашиглаж болох боловч эцсийн тестийн зөв эсэхийг хөгжүүлэгч өөрөө шаардлага, бодит үр дүн болон mutation testing-ээр баталгаажуулах ёстой.

## 12. Screenshot нотолгоо

Initial болон Final үеийн PIT/JaCoCo screenshot-уудыг тус тусын хавтсанд хадгалсан.

### 12.1 Initial screenshots

`screenshots/initial/` хавтсанд анхны JaCoCo болон PIT тайлангийн зурагнууд байна.

### 12.2 Final screenshots

`screenshots/final/` хавтсанд сайжруулсан тестийн дараах PIT тайлангийн зурагнууд байна.

## 13. Туршилтыг ажиллуулах заавар

### 13.1 Орчны хувилбар шалгах

```bash
java -version
mvn -version
```

### 13.2 JUnit тест болон JaCoCo тайлан

```bash
mvn clean verify
```

### 13.3 PIT Mutation Testing

```bash
mvn org.pitest:pitest-maven:mutationCoverage
```

### 13.4 Тайлангийн байршил

```text
target/site/jacoco/index.html
target/pit-reports/
```

## 14. Үр дүнгийн файлууд

| Файл | Агуулга |
|---|---|
| `results/jacoco-start.csv` | Анхны JaCoCo хамрах хүрээний мэдээлэл |
| `results/mvn-verify-start.txt` | Анхны Maven verify үр дүн |
| `results/pit-start.txt` | Initial PIT үр дүн |
| `results/pit-B1.txt` | B1 шатны PIT текст тайлан |
| `results/pit-B2.txt` | B2 шатны PIT текст тайлан |
| `results/mvn-test-manual-mutant.txt` | Гар мутацийн үед унасан JUnit тестийн текст лог |

## 15. Git хувилбарын түүх

B1 болон B2 сайжруулалтыг тусдаа commit-оор хадгалсан.

| Шат | Commit | Тайлбар |
|---|---|---|
| B1 | `3a733ef` | `test: strengthen assertions for B1 mutation testing` |
| B2 | `7b6227e` | `test: complete B2 mutation testing with 100 percent score` |

## 16. Дүгнэлт

Энэхүү лабораторийн ажлаар PIT Mutation Testing ашиглан JUnit тестийн чанар, үр нөлөөг үнэлж, анхны тестийн багцын сул талуудыг илрүүлэн сайжрууллаа.

Анхны туршилтаар 63 мутацаас 17-г устгаж, 46 мутац амьд үлдсэн бөгөөд Mutation Coverage 27% байсан. B1 шатанд assertion-уудыг сайжруулснаар 45 мутацыг устгаж, 71%-д хүрсэн. B2 шатанд boundary value болон логик нөхцөлүүдийг нарийвчлан шалгаснаар 63 мутацыг бүгдийг устгаж, 100%-ийн Mutation Coverage болон 100%-ийн Test Strength-д хүрсэн.

JaCoCo Line Coverage гурван шатанд 25/25 буюу 100% хэвээр байсан. Энэ нь line coverage дангаараа тестийн чанарыг бүрэн хэмжихгүйг харуулсан. Мөн гар мутацийн туршилтаар GPA 3.8-ийн босгыг өөрчилсөн алдааг `scholarship_boundaryValues` тест илрүүлсэн.

Эцэст нь AI тестийн санаа гаргахад тусалж болох ч тестийн oracle, assertion болон бодит шаардлагатай нийцэж байгаа эсэхийг хүн өөрөө шалгах шаардлагатай гэсэн дүгнэлтэд хүрэв.
