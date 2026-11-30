# Nocturne Insights
Panel financiero estático. HTML, CSS y JavaScript; motor Java independiente para practicar cálculos con BigDecimal. Sin PHP ni SQL.

## Ejecutar
Abre index.html con Live Server en VS Code (Windows/Linux), o publica el contenido de esta carpeta en la raíz de GitHub Pages. No necesita XAMPP.

## Datos
LocalStorage por navegador y origen, sin login real ni sincronización. Exporta CSV como copia de seguridad. Importación Shopify parcial: solo EUR, pagados no cancelados, coste unitario común; revisar impuestos, descuentos generales, devoluciones y duplicados. Los gastos generales no se asignan a productos. El margen no incluye impuestos no registrados.

## Java opcional
Con JDK 17, desde la raíz: `javac java/ProfitCalculator.java` y `java -cp java ProfitCalculator`. Introduce pares ingresos y costes separados por tabulador, una línea por movimiento, y termina con EOF (Ctrl+D Linux, Ctrl+Z y Enter Windows). El motor Java no se ejecuta en la web: JavaScript calcula el panel.
