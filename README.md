# Spring Boot Basics - Bean Lifecycle & Dependency Injection

I have  this project while learning Spring Boot fundamentals.

---
## ↪️Concepts Learned


### 1.Bean

A bean is an object that is created and managed by the Spring Container.


### 2.Dependency Injection (DI)

Spring automatically injects required beans into other classes.

Example:

```java
@Autowired
PaymentService paymentService;
```

### 3.IOC (Inversion of Control)

Instead of creating objects manually using `new`, Spring manages object creation and their dependencies.

### 4.POJO

POJO stands for Plain Old Java Object.

### 5.Stereotype Annotations

* `@Component`
* `@Service`
* `@Repository`
* `@Controller`

These annotations help Spring discover and create beans automatically.

### 6.Creating Beans

#### (I)Using Stereotype Annotations

```java
@Component
public class PaymentService {
}
```

#### (II)Using @Bean

```java
@Configuration
public class AppConfig {

    @Bean
    public PaymentService paymentService() {
        return new PaymentService();
    }
}
```

### 7.CommandLineRunner

`CommandLineRunner` allows code to run after the Spring application starts.

```java
@Override
public void run(String... args) {
    paymentService.pay();
}
```

### 8.Bean Lifecycle

```text
Bean Created
      ↓
Dependencies Injected
      ↓
Bean Initialized (@PostConstruct)
      ↓
Bean Used
      ↓
Bean Destroyed (@PreDestroy)
```

### 9.Lifecycle Annotations

```java
@PostConstruct
public void init() {
    System.out.println("Bean Initialized");
}
```

```java
@PreDestroy
public void destroy() {
    System.out.println("Bean Destroyed");
}
```

## Tech Stack

* Java
* Spring Boot
* Maven

## Goal

The goal of this project is to understand how Spring Boot manages beans, dependency injection, and the bean lifecycle.
# Spring Boot Basics - Bean Lifecycle & Dependency Injection

I have  this project while learning Spring Boot fundamentals.

## Concepts Learned


### 1.Bean

A bean is an object that is created and managed by the Spring Container.


### 2.Dependency Injection (DI)

Spring automatically injects required beans into other classes.

Example:

```java
@Autowired
PaymentService paymentService;
```

### 3.IOC (Inversion of Control)

Instead of creating objects manually using `new`, Spring manages object creation and their dependencies.

### 4.POJO

POJO stands for Plain Old Java Object.

### 5.Stereotype Annotations

* `@Component`
* `@Service`
* `@Repository`
* `@Controller`

These annotations help Spring discover and create beans automatically.

### 6.Creating Beans

#### (I)Using Stereotype Annotations

```java
@Component
public class PaymentService {
}
```

#### (II)Using @Bean

```java
@Configuration
public class AppConfig {

    @Bean
    public PaymentService paymentService() {
        return new PaymentService();
    }
}
```

### 7.CommandLineRunner

`CommandLineRunner` allows code to run after the Spring application starts.

```java
@Override
public void run(String... args) {
    paymentService.pay();
}
```

### 8.Bean Lifecycle

```text
Bean Created
      ↓
Dependencies Injected
      ↓
Bean Initialized (@PostConstruct)
      ↓
Bean Used
      ↓
Bean Destroyed (@PreDestroy)
```

### 9.Lifecycle Annotations

```java
@PostConstruct
public void init() {
    System.out.println("Bean Initialized");
}
```

```java
@PreDestroy
public void destroy() {
    System.out.println("Bean Destroyed");
}
```

## ↪️Tech Stack

* Java
* Spring Boot
* Maven

## ↪️Goal

The goal of this project is to understand how Spring Boot manages beans, dependency injection, and the bean lifecycle.
