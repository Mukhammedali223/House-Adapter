# House Adapter - Report

## 1. Project summary
This project demonstrates the **Adapter** structural pattern. A legacy system provides house data as a single formatted string (`LegacyHome`). `LegacyHomeAdapter` converts that legacy format into the modern `House` object (built via `House.Builder`) so client code can use a stable `HouseProvider` interface without changes.

## 2. Design and patterns used
- **Adapter (structural)**: `LegacyHomeAdapter` implements `HouseProvider` and adapts `LegacyHome`.
- **Builder**: `House.Builder` constructs immutable `House` instances safely and fluently.
- **Separation of concerns**: Legacy parsing logic is isolated in the adapter; `House` remains clean and focused on the data model.

## 3. Clean Code principles applied
- **Meaningful names**: `LegacyHomeAdapter`, `HouseProvider`, `LegacyHomeService`.
- **Single responsibility**: each class has one clear role (value objects, builder, adapter, service).
- **Small methods / small classes**: parsing logic is concise and readable.
- **Immutability**: `House` is immutable after construction.
- **Defensive programming**: builder validates required fields; adapter validates legacy format.

## 4. Implementation notes
- Legacy string format used (example):  
  `type;rooms;garage(true/false);doorMaterial;windowType;roofStyle`  
  e.g. `Brick;3;false;Metal;Double-glazed;Tile`
- Adapter parses the string, constructs `Door`, `Window`, `Roof`, and uses `House.Builder`.



