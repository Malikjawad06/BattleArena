# TDD – Test Driven Development

Jag använde TDD när jag utvecklade och testade metoden `takeDamage()`.

**RED:** Jag började med att skriva ett test som kontrollerade att negativ skada inte skulle öka spelarens HP. Testet misslyckades eftersom HP blev 130 i stället för 120.

**GREEN:** Jag ändrade metoden `takeDamage()` så att negativ skada ignoreras. Därefter körde jag testerna igen och alla 6 tester blev godkända.

**REFACTOR:** Jag kontrollerade koden efter ändringen och säkerställde att testerna fortfarande fungerade. Ett separat refactoring-steg behöver dokumenteras om jag gör ytterligare en förbättring av koden.