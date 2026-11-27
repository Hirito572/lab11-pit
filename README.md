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

---

## 1. Лабораторийн зорилго

Энэхүү лабораторийн ажлын зорилго нь PIT Mutation Testing ашиглан JUnit тестийн чанар, үр нөлөөг үнэлэхэд оршино.

Эхний шатанд JaCoCo болон PIT ашиглан кодын хамрах хүрээ, мутацийн тестийн үр дүнг хэмжсэн. Дараа нь амьд үлдсэн мутацуудыг шинжилж, тестийн нөхцөл болон assertion-уудыг сайжруулсан.

Эцсийн зорилго нь анхны Mutation Coverage-ийн үр дүнтэй харьцуулан тестийн сайжруулалтыг баталгаажуулах юм.

## 2. Хөгжүүлэлтийн орчин

Төслийг дараах орчинд ажиллуулж, туршсан.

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

### 3.1 Java

Системийн үндсэн логикийг Java хэлээр хэрэгжүүлсэн. `ScholarshipCalculator` класс нь оюутны үсгэн дүн, GPA болон тэтгэлгийн хувийг тооцоолно.

### 3.2 Apache Maven 3.9.12

Maven ашиглан төслийн dependency болон build процессыг удирдсан.

Үндсэн хэрэглээ:
- Dependency удирдах
- Java код compile хийх
- JUnit тест ажиллуулах
- JaCoCo тайлан үүсгэх
- PIT Mutation Testing ажиллуулах

### 3.3 JUnit Jupiter 5.10.2

JUnit 5 ашиглан системийн функцүүдийн зөв ажиллагааг шалгасан.

Тестүүдэд:
- `@Test`
- `assertEquals()`
- `assertThrows()`

зэрэг annotation болон assertion-уудыг ашигласан.

### 3.4 Maven Surefire Plugin 3.2.5

Maven-ийн test үе шатанд JUnit тестүүдийг ажиллуулахад ашигласан.

### 3.5 JaCoCo 0.8.12

Кодын хамрах хүрээг хэмжихэд ашигласан.

Хэмжсэн үзүүлэлтүүд:
- Line Coverage
- Branch Coverage

### 3.6 PIT Mutation Testing 1.16.1

Кодод зориудаар жижиг өөрчлөлт буюу mutation үүсгэж, тестүүд эдгээр өөрчлөлтийг илрүүлж чадаж байгаа эсэхийг шалгасан.

PIT тохиргоонд:
- PIT Maven Plugin: `1.16.1`
- PIT JUnit 5 Plugin: `1.2.1`
- Mutator group: `STRONGER`

ашигласан.

## 4. Төслийн бүтэц

```text
lab11-pit/
├── pom.xml
├── .gitignore
├── README.md
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── mn/edu/must/sqat/
│   │           └── ScholarshipCalculator.java
│   │
│   └── test/
│       └── java/
│           └── mn/edu/must/sqat/
│               └── ScholarshipCalculatorTest.java
│
├── results/
│   ├── jacoco-start.csv
│   ├── mvn-verify-start.txt
│   └── pit-start.txt
│
└── screenshots/
    ├── initial/
    │   ├── 01-jacoco-initial.png
    │   ├── 02-pit-class-initial.png
    │   ├── 03-pit-gpa-initial.png
    │   ├── 04-pit-lettergrade-initial.png
    │   ├── 05-pit-scholarship-initial.png
    │   ├── 06-pit-summary-initial.png
    │   └── 07-pit-tests-initial.png
    │
    └── final/
        ├── 01-pit-summary-final.png
        ├── 02-pit-class-final.png
        ├── 03-pit-lettergrade-final.png
        ├── 04-pit-coverage-final.png
        ├── 05-pit-mutations-final-1.png
        ├── 06-pit-mutations-final-2.png
        └── 07-pit-tests-final.png
```

## 5. Системийн тайлбар

Энэхүү лабораторийн ажилд Scholarship Calculator буюу оюутны сурлагын үзүүлэлтэд үндэслэн дүн, голч болон тэтгэлгийн хувийг тооцоолох системийг тестэлсэн.

Үндсэн Java класс:

`mn.edu.must.sqat.ScholarshipCalculator`

Тус класс дараах гурван үндсэн методтой.

### 5.1 letterGrade(double score)

Оюутны авсан оноонд үндэслэн үсгэн дүн тодорхойлно.

| Оноо | Үсгэн дүн |
|---|---|
| 90–100 | A |
| 80–89 | B |
| 70–79 | C |
| 60–69 | D |
| 0–59 | F |

Оноо 0–100 хязгаараас гадуур байвал `IllegalArgumentException` үүсгэнэ.

### 5.2 gpa(double[] scores)

Оюутны оноонуудыг үсгэн дүн болон GPA оноонд хөрвүүлж, дундаж GPA тооцоолно.

| Үсгэн дүн | GPA |
|---|---:|
| A | 4 |
| B | 3 |
| C | 2 |
| D | 1 |
| F | 0 |

Дараах нөхцөлүүдийг шалгана:
- `null` массив
- Хоосон массив
- Хүчинтэй бус оноо
- Олон онооны дундаж тооцоолол

### 5.3 scholarship(double gpa, int credits, boolean hasViolation)

Оюутны GPA, кредит болон зөрчлийн нөхцөлд үндэслэн тэтгэлгийн хувийг тодорхойлно.

| Нөхцөл | Тэтгэлэг |
|---|---:|
| GPA ≥ 3.8 ба кредит ≥ 15 | 100% |
| GPA ≥ 3.4 ба кредит ≥ 12 | 70% |
| GPA ≥ 3.0 | 50% |
| Бусад тохиолдол | 0% |
| Зөрчилтэй оюутан | 0% |

Мөн GPA болон кредитийн хүчинтэй утгын хязгаарыг шалгана.

## 6. JUnit тестийн хэрэгжилт

`ScholarshipCalculatorTest.java` файлд нийт **13 тестийн метод** хэрэгжүүлсэн.

Тестийн зорилго нь зөвхөн функцийн хэвийн ажиллагааг шалгахаас гадна хязгаарын утга, буруу оролт, логик нөхцөлүүдийг шалгахад оршино.

Тестүүдээр дараах нөхцөлүүдийг хамруулсан:

- Үсгэн дүнгийн зөв тооцоолол
- Онооны хязгаарын утгууд
- Хүчинтэй бус оноо
- GPA тооцоолол
- `null` болон хоосон массив
- Тэтгэлгийн хувь тооцоолол
- GPA болон кредитийн босго утгууд
- Зөрчилтэй оюутны тэтгэлэг
- Хүчинтэй бус GPA болон кредит

Тестийн үр дүнг `assertEquals()` болон `assertThrows()` ашиглан баталгаажуулсан.

## 7. PIT Mutation Testing тохиргоо

PIT тохиргоог `pom.xml` файлд тодорхойлсон.

| Тохиргоо | Утга |
|---|---|
| Plugin | `pitest-maven` |
| Version | `1.16.1` |
| JUnit 5 Plugin | `pitest-junit5-plugin` |
| JUnit 5 Plugin Version | `1.2.1` |
| Target Classes | `mn.edu.must.sqat.*` |
| Target Tests | `mn.edu.must.sqat.*` |
| Mutator Group | `STRONGER` |

PIT нь кодын оператор болон нөхцөлүүдэд өөрчлөлт оруулж, эдгээр өөрчлөлтийг JUnit тестүүд илрүүлж байгаа эсэхийг шалгана.

Үндсэн үр дүн:
- **Killed:** Тест мутацыг илрүүлж устгасан.
- **Survived:** Тест мутацыг илрүүлж чадаагүй.
- **Mutation Coverage:** Үүсгэсэн мутацуудын хэдэн хувийг устгасныг харуулна.

## 8. Туршилтын үр дүн

### 8.1 Анхны үр дүн (Initial)

Анхны тестийн багцыг ажиллуулахад дараах үр дүн гарсан.

| Үзүүлэлт | Initial |
|---|---:|
| JaCoCo Line Coverage | 25/25 (100%) |
| JaCoCo Branch Coverage | 38/41 (ойролцоогоор 92.7%) |
| Generated Mutations | 63 |
| Killed Mutations | 17 |
| Survived Mutations | 46 |
| Mutation Coverage | 27% |

Анхны тестүүд кодын мөрүүдийг бүрэн хамарсан боловч зарим логик өөрчлөлт болон операторын мутацыг илрүүлж чадаагүй.

### 8.2 Сайжруулсан үр дүн (Final)

Тестийн нөхцөл болон assertion-уудыг сайжруулсны дараа дараах үр дүн гарсан.

| Үзүүлэлт | Final |
|---|---:|
| JUnit Test Methods | 13 |
| Test Failures | 0 |
| Test Errors | 0 |
| JaCoCo Line Coverage | 25/25 (100%) |
| Generated Mutations | 63 |
| Killed Mutations | 63 |
| Survived Mutations | 0 |
| Mutation Coverage | 100% |
| Test Strength | 100% |
| Build Status | SUCCESS |

PIT-ийн эцсийн туршилтаар үүсгэсэн 63 мутацыг бүгдийг нь тестүүд илрүүлж устгасан.

## 9. Initial ба Final үр дүнгийн харьцуулалт

| Үзүүлэлт | Initial | Final |
|---|---:|---:|
| Generated Mutations | 63 | 63 |
| Killed Mutations | 17 | 63 |
| Survived Mutations | 46 | 0 |
| Mutation Coverage | 27% | 100% |
| JaCoCo Line Coverage | 100% | 100% |

**Үр дүн:** Mutation Coverage 27%-аас 100% болж нэмэгдсэн. Амьд үлдсэн мутацийн тоо 46-аас 0 болсон.

Энэ нь тестийн багцыг сайжруулснаар кодын логик өөрчлөлтүүдийг илрүүлэх чадвар нэмэгдсэнийг харуулж байна.

## 10. Screenshot нотолгоо

Туршилтын үр дүнг баталгаажуулах зорилгоор Initial болон Final үеийн screenshot-уудыг тусад нь хадгалсан.

### 10.1 Initial screenshots

`screenshots/initial/` хавтсанд анхны JaCoCo болон PIT тайлангууд байрлана.

1. `01-jacoco-initial.png`
2. `02-pit-class-initial.png`
3. `03-pit-gpa-initial.png`
4. `04-pit-lettergrade-initial.png`
5. `05-pit-scholarship-initial.png`
6. `06-pit-summary-initial.png`
7. `07-pit-tests-initial.png`

### 10.2 Final screenshots

`screenshots/final/` хавтсанд сайжруулсан тестийн дараах PIT тайлангууд байрлана.

1. `01-pit-summary-final.png`
2. `02-pit-class-final.png`
3. `03-pit-lettergrade-final.png`
4. `04-pit-coverage-final.png`
5. `05-pit-mutations-final-1.png`
6. `06-pit-mutations-final-2.png`
7. `07-pit-tests-final.png`

## 11. Туршилтыг ажиллуулах заавар

### 11.1 Төслийг шалгах

```bash
java -version
mvn -version
```

### 11.2 JUnit тест болон JaCoCo тайлан

```bash
mvn clean verify
```

### 11.3 PIT Mutation Testing

```bash
mvn org.pitest:pitest-maven:mutationCoverage
```

### 11.4 JaCoCo HTML тайлан

```text
target/site/jacoco/index.html
```

### 11.5 PIT HTML тайлан

```text
target/pit-reports/
```

## 12. Үр дүнгийн хадгалалт

`results/` хавтсанд анхны туршилтын үр дүнг хадгалсан.

| Файл | Агуулга |
|---|---|
| `jacoco-start.csv` | Анхны JaCoCo хамрах хүрээний мэдээлэл |
| `mvn-verify-start.txt` | Анхны Maven verify үр дүн |
| `pit-start.txt` | Анхны PIT Mutation Testing үр дүн |

Эцсийн үр дүнг `screenshots/final/` хавтсанд хадгалсан screenshot-уудаар баримтжуулсан.

## 13. Дүгнэлт

Энэхүү лабораторийн ажлаар PIT Mutation Testing ашиглан JUnit тестийн чанар, үр нөлөөг үнэлж, анхны тестийн багцын сул талуудыг илрүүлэн сайжрууллаа.

Анхны туршилтаар 63 мутацаас 17-г нь устгаж, 46 мутац амьд үлдсэн бөгөөд Mutation Coverage 27% байсан.

Тестийн нөхцөл, assertion болон хязгаарын утгуудыг сайжруулсны дараа 63 мутацаас 63-ыг нь устгаж, 100% Mutation Coverage-д хүрсэн.

Мөн JaCoCo Line Coverage 100% буюу 25 мөрөөс 25 мөрийг хамарсан хэвээр байна.

Энэхүү үр дүн нь кодын мөрүүдийг хамрах нь дангаараа тестийн чанарыг бүрэн илэрхийлэхгүй бөгөөд логик нөхцөл, хязгаарын утга, буруу оролтуудыг нарийвчлан шалгах нь чухал болохыг харууллаа.
