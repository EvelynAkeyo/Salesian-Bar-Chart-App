# Salesian High School Basketball Bar Chart App

This is a native Android application built in Kotlin that accepts points scored by 5 basketball players and generates a text-based bar chart using asterisks `*` to represent the points. 

## Purpose
The primary purpose of this app is to take numerical input for a fixed set of players and visually display their scores in a clean, easily readable text format. It demonstrates handling UI inputs, loops, input validation, and string manipulation in Kotlin.

## How the Bar Chart Logic Works
The bar chart is generated when the "Generate" button is clicked:
1. The app reads the string input from 5 separate `EditText` fields.
2. It validates that none of the inputs are empty and that the numbers are not negative. If they are, a `Toast` message is shown and the operation is aborted.
3. A list of predefined player names is zipped with their corresponding points.
4. Using a `for` loop, it iterates over each player.
5. `padEnd(5, ' ')` is used on the player names to left-align them consistently, so the asterisks start at the same column.
6. A `repeat` block or `String(CharArray(count) { '*' })` generates the required number of asterisks.
7. The output strings are concatenated with newlines and displayed in a monospace `TextView`.

## UI Design Decisions
- **Clean Layout**: A vertically oriented layout ensures the input fields flow logically down the screen.
- **Input Constraints**: The `inputType="number"` attribute is set on `EditTexts` to prevent the entry of alphabetic characters, simplifying validation.
- **Monospace Font**: `fontFamily="monospace"` is used on the output `TextView` to guarantee that characters (including spaces) have equal width, ensuring perfectly aligned chart bars.
- **Clear Actions**: Two distinct buttons for "Generate" and "Clear" provide a straightforward user flow.

## Screenshots

### Initial State
![Initial State Placeholder](screenshots/initial_state.png)

### Generated Chart
![Generated Chart Placeholder](screenshots/generated_chart.png)

### Error Validation (Empty/Negative)
![Error Validation Placeholder](screenshots/error_validation.png)
