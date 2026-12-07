# VectorRecord

## Popis
`VectorRecord` je datový model (DTO) představující jeden uložený vektorový výpočet. Uchovává souřadnice dvou vstupních vektorů, typ provedené operace (sčítání nebo odčítání), souřadnice výsledného vektoru a jeho délku.

## Metody
### `VectorRecord(...)` (Konstruktor)
- **Popis**: Vytvoří novou instanci `VectorRecord` se všemi datovými poli načtenými z databáze.

### `getId()`
- **Popis**: Vrací jedinečný identifikátor záznamu v databázi.

### `getX1()`, `getY1()`
- **Popis**: Vracejí složky X a Y prvního vektoru.

### `getX2()`, `getY2()`
- **Popis**: Vracejí složky X a Y druhého vektoru.

### `getOperation()`
- **Popis**: Vrací řetězec určující operaci (`"Addition"` nebo `"Subtraction"`).

### `getResultX()`, `getResultY()`
- **Popis**: Vracejí složky X a Y výsledného vektoru.

### `getLength()`
- **Popis**: Vrací vypočítanou délku výsledného vektoru.
