# H.8 German spell checker

Open this existing folder as a project in NetBeans and run it with **Run Project** (F6). The project uses JDK 23, as configured in its NetBeans properties. The supplied `DE_Wortliste_UTF8.txt` must stay in the project folder, which is the default working directory when running from NetBeans.

Type or paste German text into the upper text area. Use **AL**, **HS**, or **TS** to check it with one dictionary type, or **Check and compare** to run all three and see their elapsed times. The lower area lists each unknown word and its position. Correct the upper text and run the check again.

Each checker loads the same dictionary and uses the same loop in `analyseText`. Only the collection used to store the words differs. The comparison times cover splitting the text and looking up words. The window waits for each check to finish, so long texts can take a while with the `ArrayList`.

Words are sequences of Unicode letters and combining marks. Lookup matches the spelling and capitalization in the word list. Punctuation (including hyphens) separates words. Each error stores the word and its zero-based index in the text (the first word is 0). A word absent from the supplied list is reported as unknown even if it is valid German. `MainFrame.form` contains the components made in the NetBeans GUI designer. `MainFrame` reads the input and displays the results from `SpellChecker`.
