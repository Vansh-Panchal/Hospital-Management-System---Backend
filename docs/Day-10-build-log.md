# Day 10 Build Log - Introduction to Unit Testing

## Time Spent

**Total:** 6 Hours

## Objective

Today's goal was to learn and understand Unit Testing in Java Spring Boot applications.

Before implementing tests for individual modules, the focus was on understanding how unit testing works, why it is important, and how to isolate a class from its external dependencies.

The main technologies learned today were:

- JUnit 5
- Mockito
- Unit Testing
- Mocking Dependencies
- Assertions
- Test Lifecycle
- Verification

## What I Learned

### Unit Testing Concepts

- JUnit 5
- Mockito
- Test Cases
- Assertions
- Mock Objects
- Dependency Isolation
- `@Mock`
- `@InjectMocks`
- `@BeforeEach`
- `@Test`
- `when()`
- `thenReturn()`
- `thenThrow()`
- `verify()`
- `assertEquals()`
- `assertThrows()`
- `assertNotNull()`
- Testing Success Scenarios
- Testing Failure Scenarios

### Unit Testing

Learned that unit testing means testing a small individual unit of application logic independently.

For a Spring Boot application, the service layer can be tested without starting the complete Spring application.

**Example:**

```
Controller
    ↓
Service
    ↓
Repository
```

During unit testing of the Service:

```
Service
   ↓
Mock Repository
```

The real database is not required.

### JUnit 5

Learned how JUnit 5 is used to create and execute Java test cases.

**Basic structure:**

```java
@Test
void testMethod() {

}
```

JUnit provides assertions to verify expected results.

**Examples:**

```java
assertEquals(expected, actual);
assertNotNull(result);
assertThrows(Exception.class, () -> {});
```

### Mockito

Learned how Mockito is used to create fake/mock objects for dependencies.

**Example:**

```java
@Mock
private UserRepository userRepository;
```

Mockito allows us to define how the dependency should behave.

**Example:**

```java
when(userRepository.findByEmail("test@gmail.com"))
        .thenReturn(Optional.of(user));
```

### @InjectMocks

Learned how `@InjectMocks` creates the class being tested and injects mocked dependencies into it.

**Example:**

```java
@InjectMocks
private AuthenticationServiceImpl authenticationService;
```

If the service has:

```java
private UserRepository userRepository;
private PasswordEncoder passwordEncoder;
```

Mockito injects the mocked dependencies into the service.

### @Mock

Used to create mock dependencies.

**Example:**

```java
@Mock
private UserRepository userRepository;

@Mock
private PasswordEncoder passwordEncoder;
```

These objects are not real implementations.

They are controlled by the test.

### @BeforeEach

Learned how `@BeforeEach` executes before every test case.

**Example:**

```java
@BeforeEach
void setUp() {

}
```

It can be used to prepare common test data before each test.

### Mocking Repository

Instead of connecting to the actual database:

```java
when(userRepository.findByEmail("test@gmail.com"))
        .thenReturn(Optional.of(user));
```

The repository behavior is simulated.

This makes the test:

- Faster
- Independent
- Predictable
- Easier to maintain

### Testing Exceptions

Learned how to test whether a method throws the expected exception.

**Example:**

```java
assertThrows(
    ResourceNotFoundException.class,
    () -> service.getUserById(1L)
);
```

This verifies that the correct exception is thrown for invalid input.

### Verification

Learned how Mockito verifies whether a dependency method was called.

**Example:**

```java
verify(userRepository).save(user);
```

This verifies that `save()` was actually called.

Can also verify that a method was never called:

```java
verify(userRepository, never()).save(any());
```

## Types of Test Cases Learned

### Positive Test Cases

Verify that the method works correctly with valid input.

**Example:**

- Valid Login
- Valid User
- Valid Password
- Expected Token Generated

### Negative Test Cases

Verify that invalid input is handled correctly.

**Example:**

- Invalid Email
- Invalid Password
- User Not Found
- Invalid Token
- Expired Token

## Testing Approach

The testing approach learned today:

```
Arrange
   ↓
Act
   ↓
Assert
```

**Arrange** — Prepare test data and mock behavior.

**Act** — Execute the method being tested.

**Assert** — Verify the expected result.

**Example:**

```java
@Test
void shouldReturnUser() {

    // Arrange
    when(userRepository.findById(1L))
            .thenReturn(Optional.of(user));

    // Act
    User result = service.getUserById(1L);

    // Assert
    assertNotNull(result);
    assertEquals(1L, result.getId());
}
```

## Testing Architecture

The application does not require the complete Spring Boot application for unit tests.

```
JUnit
  ↓
Test Class
  ↓
Service Under Test
  ↓
Mockito Mocks
  ↓
Repository / External Dependencies
```

The database and external services are not used during unit testing.

## Important Annotations Learned

- `@Test`
- `@BeforeEach`
- `@Mock`
- `@InjectMocks`

## Important Mockito Methods Learned

- `when()`
- `thenReturn()`
- `thenThrow()`
- `verify()`
- `never()`
- `any()`

## Important JUnit Assertions Learned

- `assertEquals()`
- `assertNotNull()`
- `assertNull()`
- `assertTrue()`
- `assertFalse()`
- `assertThrows()`

## Key Takeaways

- Unit testing verifies individual pieces of application logic independently.
- JUnit 5 is used to create and execute test cases.
- Mockito is used to mock dependencies.
- Mocking avoids connecting to real databases during unit testing.
- `@InjectMocks` injects mocked dependencies into the class under test.
- `assertThrows()` is useful for testing exception scenarios.
- `verify()` confirms that expected repository or dependency methods were called.
- Both successful and failure scenarios should be tested.
- Unit tests should be fast, isolated, and deterministic.
