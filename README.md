# Student Grade Management System (Test Project)

이 프로젝트는 학생들의 성적을 관리하고 성적에 따른 평점을 계산하는 간단한 Java Spring Boot 애플리케이션입니다.

## 🛠 주요 기술 스택

- **언어:** Java 21
- **프레임워크:** Spring Boot 4.0.4
- **빌드 도구:** Gradle
- **데이터베이스:** H2 (In-Memory)
- **템플릿 엔진:** Mustache
- **기술:** Spring Data JPA, Java Streams

## 🚀 주요 기능

- **성적 계산:** 각 학생의 과목 점수를 바탕으로 평균 점수와 등급(A-F)을 자동으로 산출합니다.
- **스트림 필터링:** Java Stream API를 사용하여 특정 기준(예: 평균 80점 이상)을 충족하는 학생을 선별합니다.
- **데이터 관리:** Spring Data JPA를 통한 데이터 영속성 관리 (설정 포함).

## 📁 프로젝트 구조

- `src/main/java/com/javaprograming/test/`
  - `Main.java`: Stream API를 활용한 성적 처리 데모 실행 클래스.
  - `Student.java`: 학생 객체 모델링 및 성적 계산 로직 포함.
  - `TestApplication.java`: Spring Boot 애플리케이션의 메인 엔트리 포인트.
- `src/main/resources/`
  - `application.properties`: 데이터베이스 및 애플리케이션 설정.
  - `templates/`: Mustache 템플릿 파일 위치.

## 🏃 실행 방법

### 콘솔 데모 실행 (Main.java)

`Main.java`를 실행하면 미리 정의된 학생 데이터를 바탕으로 필터링된 결과가 콘솔에 출력됩니다.

```bash
./gradlew run --args='com.javaprograming.test.Main'
# 또는 IDE에서 Main.java 직접 실행
```

### Spring Boot 애플리케이션 실행

```bash
./gradlew bootRun
```

## 📝 개발 노트

- `Student` 클래스는 현재 수동으로 생성자와 메서드가 작성되어 있으나, `build.gradle`에 Lombok 설정이 포함되어 있어 향후 `@Data` 등의 어노테이션으로 리팩토링이 가능합니다.
- JPA 및 H2 DB 설정이 포함되어 있어 웹 기반의 CRUD 기능으로 확장하기에 용이한 구조입니다.
