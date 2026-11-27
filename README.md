# Lab 11 — PIT Mutation Testing

**Хичээл:** Программ хангамжийн чанарын баталгаа ба тест  
**Сэдэв:** PIT Mutation Testing  
**Төслийн нэр:** Scholarship Calculator Testing

---

## 1. Лабораторийн зорилго

Энэхүү лабораторийн ажлын зорилго нь PIT Mutation Testing ашиглан JUnit тестүүдийн чанар, үр нөлөөг үнэлэх, амьд үлдсэн мутацуудыг илрүүлэх, тестийн нөхцөл болон assertion-уудыг сайжруулах замаар Mutation Coverage-ийг нэмэгдүүлэхэд оршино.

## 2. Ашигласан технологи

- Java 17
- Apache Maven
- JUnit 5
- JaCoCo 0.8.12
- PIT Mutation Testing 1.16.1
- Git / GitHub

## 3. Төслийн бүтэц

```text
lab11-pit/
├── pom.xml
├── .gitignore
├── src/
│   ├── main/java/mn/edu/must/sqat/
│   │   └── ScholarshipCalculator.java
│   └── test/java/mn/edu/must/sqat/
│       └── ScholarshipCalculatorTest.java
├── results/
│   ├── jacoco-start.csv
│   ├── mvn-verify-start.txt
│   └── pit-start.txt
├── screenshots/
│   ├── initial/
│   └── final/
└── README.md
```

## 4. Тестлэсэн систем

`ScholarshipCalculator` класс нь дараах үндсэн функцүүдтэй.

### 4.1 letterGrade()

Оюутны оноонд үндэслэн үсгэн дүн тодорхойлно.

- 90–100: A
- 80–89: B
- 70–79: C
- 60–69: D
- 0–59: F

0–100 хязгаараас гадуурх утгад `IllegalArgumentException` үүсгэнэ.

### 4.2 gpa()

Оюутны оноонуудыг үсгэн дүн болон голчийн оноонд хөрвүүлж дундаж GPA тооцоолно.

- A = 4
- B = 3
- C = 2
- D = 1
- F = 0

Null болон хоосон массив, мөн буруу онооны утгуудыг шалгана.

### 4.3 scholarship()

Оюутны GPA, кредит болон зөрчлийн нөхцөлд үндэслэн тэтгэлгийн хувийг тодорхойлно.

- GPA ≥ 3.8, кредит ≥ 15: 100%
- GPA ≥ 3.4, кредит ≥ 12: 70%
- GPA ≥ 3.0: 50%
- Бусад тохиолдолд: 0%
- Зөрчилтэй бол: 0%

GPA болон кредитийн буруу утгуудыг мөн шалгана.

## 5. Тестийн сайжруулалт

Эхний тестийн багцад assertion-ууд хангалтгүй байсан тул зарим мутац амьд үлдэж байв.

Тестүүдийг сайжруулахдаа:

- Үр дүнг `assertEquals()` ашиглан яг таг шалгасан.
- Буруу оролтын нөхцөлийг `assertThrows()` ашиглан шалгасан.
- Хязгаарын утгуудыг тусад нь тестэлсэн.
- Тэтгэлэг олгох нөхцөлүүдийг бие даан шалгасан.
- Зөрчилтэй хэрэглэгчид тэтгэлэг олгохгүй байх нөхцөлийг шалгасан.
- GPA болон кредитийн нөхцөлүүдийг тус тусад нь шалгасан.

Эцсийн тестийн багц нийт 13 тестийн методтой.

## 6. Туршилтын үр дүн

### 6.1 Анхны үр дүн (Initial)

| Үзүүлэлт | Үр дүн |
|---|---:|
| JaCoCo Line Coverage | 25/25 (100%) |
| JaCoCo Branch Coverage | 38/41 (ойролцоогоор 92.7%) |
| Generated Mutations | 63 |
| Killed Mutations | 17 |
| Survived Mutations | 46 |
| Mutation Coverage | 27% |

Анхны тестүүд кодын мөрүүдийг бүрэн хамарсан боловч зарим логик нөхцөл болон операторын өөрчлөлтийг илрүүлж чадахгүй байв.

### 6.2 Сайжруулсан үр дүн (Final)

| Үзүүлэлт | Үр дүн |
|---|---:|
| JUnit Tests | 13 |
| Test Failures | 0 |
| Test Errors | 0 |
| JaCoCo Line Coverage | 25/25 (100%) |
| Generated Mutations | 63 |
| Killed Mutations | 63 |
| Survived Mutations | 0 |
| Mutation Coverage | 100% |
| Test Strength | 100% |
| Build | SUCCESS |

Сайжруулсан тестүүд PIT-ээр үүсгэсэн бүх 63 мутацыг илрүүлж устгасан. Туршилт `BUILD SUCCESS` үр дүнтэй дууссан.

## 7. Initial ба Final үр дүнгийн харьцуулалт

| Үзүүлэлт | Initial | Final |
|---|---:|---:|
| Mutation Coverage | 27% | 100% |
| Killed Mutations | 17 | 63 |
| Survived Mutations | 46 | 0 |
| Line Coverage | 100% | 100% |

Тестийн assertion болон хязгаарын нөхцөлүүдийг сайжруулснаар Mutation Coverage 27%-аас 100% болж нэмэгдсэн.

## 8. Screenshot нотолгоо

### 8.1 Initial үр дүн

Анхны JaCoCo болон PIT тайлангийн screenshot-ууд `screenshots/initial/` хавтсанд байрлана.

1. `01-jacoco-initial.png`
2. `02-pit-class-initial.png`
3. `03-pit-gpa-initial.png`
4. `04-pit-lettergrade-initial.png`
5. `05-pit-scholarship-initial.png`
6. `06-pit-summary-initial.png`
7. `07-pit-tests-initial.png`

### 8.2 Final үр дүн

Сайжруулсан тестийн дараах PIT тайлангийн screenshot-ууд `screenshots/final/` хавтсанд байрлана.

1. `01-pit-summary-final.png`
2. `02-pit-class-final.png`
3. `03-pit-lettergrade-final.png`
4. `04-pit-coverage-final.png`
5. `05-pit-mutations-final-1.png`
6. `06-pit-mutations-final-2.png`
7. `07-pit-tests-final.png`

## 9. Ажиллуулах командууд

### 9.1 Maven тест болон JaCoCo тайлан

```bash
mvn clean verify
```

### 9.2 PIT Mutation Testing

```bash
mvn org.pitest:pitest-maven:mutationCoverage
```

### 9.3 JaCoCo HTML тайлан

```text
target/site/jacoco/index.html
```

### 9.4 PIT HTML тайлан

```text
target/pit-reports/
```

## 10. Үр дүнгийн тайлбар

Анхны туршилтаар 63 мутацаас 17-г нь устгаж, 46 мутац амьд үлдсэн. Энэ нь анхны тестүүд кодын мөрүүдийг хамарсан ч логик өөрчлөлтүүдийг хангалттай илрүүлж чадахгүй байсныг харуулсан.

Тестүүдийг сайжруулсны дараа PIT-ээр үүсгэсэн 63 мутацыг бүгдийг нь устгаж, 100% Mutation Coverage-д хүрсэн.

Мөн JaCoCo Line Coverage 100% буюу 25 мөрөөс 25 мөрийг хамарсан хэвээр байна.

## 11. Дүгнэлт

Энэхүү лабораторийн ажлаар PIT Mutation Testing ашиглан тестийн чанарыг үнэлж, анхны тестийн багцын сул талуудыг илрүүлэн сайжрууллаа.

Анхны Mutation Coverage 27% байсан бол сайжруулсан тестийн багцаар 63 мутацаас 63-ыг нь устгаж, 100% Mutation Coverage-д хүрсэн.

Энэ нь зөвхөн кодын мөрүүдийг хамрахаас гадна логик нөхцөл, хязгаарын утга болон буруу оролтуудыг нарийвчлан шалгах нь тестийн чанарт чухал болохыг харууллаа.
