# DSA Visualizer Backend

Spring Boot service that returns algorithm execution steps for the React frontend.

## Run

```bash
mvn spring-boot:run
```

Runs at `http://localhost:8080`.

If Maven is not installed globally on your machine, use the project-local launcher:

```bash
.\mvnw.cmd spring-boot:run
```

## Endpoints

- `POST /api/visualizer/bubble-sort`
- `POST /api/visualizer/binary-search`

Request shape:

```json
{
  "values": [34, 12, 78, 23, 9, 56],
  "target": 23
}
```

`target` is only required for binary search.

## Response (example)

```json
{
  "algorithm": "bubbleSort",
  "steps": [
    {
      "values": [34, 12, 78],
      "comparedIndices": [0, 1],
      "sortedFrom": 3,
      "low": null,
      "high": null,
      "foundIndex": null,
      "message": "Comparing adjacent values at positions 0 and 1."
    }
  ]
}
```
