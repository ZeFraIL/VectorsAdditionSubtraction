# VectorRecord

## Description
`VectorRecord` is a Data Transfer Object (DTO) or Model class that represents a single saved vector calculation. It stores the coordinates of two input vectors, the type of operation performed (Addition or Subtraction), the resulting vector coordinates, and the magnitude (length) of the result.

## Methods
### `VectorRecord(...)` (Constructor)
- **Description**: Initializes a new instance of `VectorRecord` with all the necessary data fields retrieved from the database.

### `getId()`
- **Description**: Returns the unique identifier of the record in the database.

### `getX1()`, `getY1()`
- **Description**: Return the X and Y components of the first vector.

### `getX2()`, `getY2()`
- **Description**: Return the X and Y components of the second vector.

### `getOperation()`
- **Description**: Returns a string indicating whether the operation was "Addition" or "Subtraction".

### `getResultX()`, `getResultY()`
- **Description**: Return the X and Y components of the resulting vector.

### `getLength()`
- **Description**: Returns the calculated magnitude (length) of the resulting vector.
