# AcLoTeL Visuals

Клиентский Fabric-мод (Minecraft 1.21.11) в стиле «жидкого стекла»:
стеклянный ClickGUI (Right Shift), HUD (watermark, координаты, ArrayList), снегопад.
Логотип - аксолотль в ведре (оригинальный рисунок, `assets/aclotelvisuals/textures/gui/logo.png`).

Это оригинальная реализация. Код и ресурсы HappyVisual / других модов не используются.

## Сборка
```
gradle wrapper      # один раз, если нет gradlew
./gradlew build
```
Готовый jar: `build/libs/aclotel-visuals-1.0.0.jar` (кладите в `mods/`, нужен Fabric Loader + Fabric API).

## Если сборка падает
Версии в `gradle.properties` и названия классов Minecraft (Mojang mappings) меняются между релизами.
Актуальные версии: https://fabricmc.net/develop/ . Код не компилировался в моём окружении -
ошибки импортов/сигнатур (HUD API, `MouseButtonEvent`, `KeyMapping.Category`) правятся за пару минут по подсказкам IDE.

## Свой логотип
Замените `src/main/resources/assets/aclotelvisuals/textures/gui/logo.png` (и `icon.png` рядом) своим файлом
и укажите его размер в `Hud.LOGO_W` / `Hud.LOGO_H`. Используйте только своё изображение или то, на которое есть разрешение автора.
