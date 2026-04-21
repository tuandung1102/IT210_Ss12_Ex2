//plugins {
//    id 'java'
//    id 'org.springframework.boot' version '4.0.5'
//    id 'io.spring.dependency-management' version '1.1.7'
//}
//
//group = 'com.example'
//version = '0.0.1-SNAPSHOT'
//
//java {
//    toolchain {
//        languageVersion = JavaLanguageVersion.of(21)
//    }
//}
//
//repositories {
//    mavenCentral()
//}
//
//dependencies {
//    // Spring Web
//    implementation 'org.springframework.boot:spring-boot-starter-web'
//
//    // Validation (ĐÚNG)
//    implementation 'org.springframework.boot:spring-boot-starter-validation'
//
//    // Lombok (ĐÚNG)
//    compileOnly 'org.projectlombok:lombok'
//    annotationProcessor 'org.projectlombok:lombok'
//
//    // Test
//    testImplementation 'org.springframework.boot:spring-boot-starter-test'
//}
//
//tasks.named('test') {
//    useJUnitPlatform()
//}