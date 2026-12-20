The `DigitalProductTest`, `ProductServiceTest`, and `InMemoryProductRepositoryTest` classes test price and discount validation, product retrieval and saving, deletion, exception handling, and repository ID assignment.

In `ProductServiceTest`, the repository is mocked using Mockito so that the service can be tested independently of the real repository implementation, meaning test failures help identify problems in the service logic or its interactions with the repository.

The coverage report showed 71% line coverage for `ProductService`, exceeding the 70% target, while methods such as `findByName()` and `getAllSummaries()` still need dedicated tests.