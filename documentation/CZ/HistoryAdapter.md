# HistoryAdapter

## Popis
`HistoryAdapter` propojuje položky `VectorRecord` s Material 3 kartami `item_vector_record.xml`. Každá karta zobrazuje barevný štítek `+` / `−`, lokalizovaný název operace, pilulku délky, vstupní a výsledné souřadnice, vypočtený úhel $\theta$ a skalární součin $v_1 \cdot v_2$ a rychlá ikonová tlačítka **Sdílet** a **Smazat**, přičemž klepnutí na kartu otevře vektory na plátně souhrnu.

## Rozhraní
### `OnRecordActionListener`
- `onOpenRecord(VectorRecord)` — otevře záznam v `SummaryFragment`.
- `onShareRecord(VectorRecord)` — nasdílí formátovaný matematický přehled záznamu.
- `onDeleteRecord(VectorRecord, int)` — smaže záznam s podporou Zpět (Undo).

## Metody
### `setRecords(List<VectorRecord>)` / `getRecords()`
- **Popis**: nahradí nebo vrátí kopii aktuálně zobrazeného seznamu (používá se pro filtrování a export CSV).

### `getRecordAt(int)` / `removeAt(int)` / `insertAt(int, VectorRecord)`
- **Popis**: podporují mazání přejetím prstu a přesné obnovení Undo na původní pozici.

### `onBindViewHolder(ViewHolder, int)`
- **Popis**: stylizuje štítky operace, formátuje souřadnice a metriky přes `VectorMath` a připojuje posluchače pro otevření, sdílení a smazání.
