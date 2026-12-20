# Workshop challenge | 35 minutes | 15 marks

Part 1 of 2   /   Work on paper. A workshop has stations numbered 0 to limit - 1. Draw n distinct random targets once per challenge, shared by everyone. Assume 1 <= n <= limit.

## 01   Model the Challenge class (6)

Draw model-only UML. Include typed fields with visibility (3), a constructor and private draw method (1), private score and public submit and bestFor methods (2). Show parameters and return types. Each submission is an int[] of n distinct valid station numbers.

## 02   Defend your collections (3)

A score is the percentage of targets found, expressed as a double. Store the highest score per name. Explain how you guarantee unique targets (1), look up a participant (1) and distinguish an unknown name returning null from a genuine zero (1).

## 03   Trace two submissions (3)

Explain your random draw in two sentences (1). Targets are {0,2,4,7,9}. Lina submits {0,1,2,3,5} and then {1,2,3,5,6}. Give both percentages (1) and the result of bestFor("Lina") after the second attempt (1).

## 04   Analyse one submission (3)

Count the membership tests (1). Give the expected running time including the score update (1) and additional working space excluding stored scores (1). State your assumptions.

Stop at 35 minutes. Keep your answers for marking and turn to Rescue route. The two parts are independent. The full mock lasts 100 minutes and carries 60 marks.
