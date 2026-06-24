# junit4-sample

A minimal Maven + **JUnit 4** project used as a Kaydence eval fixture for the
JUnit 4 → JUnit 5 migration playbook and its CI-verification step.

- `Calculator` + `CalculatorTest` (JUnit 4 idioms: `@Before`/`@BeforeClass`/`@After`,
  `org.junit.Assert`, `@Test(expected = …)`).
- **Maven CI** GitHub Actions workflow runs `mvn -B test` on every `push` and
  `pull_request`, so the base commit is green and migration PRs are checked the
  same way.

All tests pass — a clean green baseline.
