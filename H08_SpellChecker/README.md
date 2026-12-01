# H.8 German spell checker

Open this existing folder as a project in NetBeans and run it with **Run Project** (F6). The project uses JDK 23, as configured in its NetBeans properties. The supplied `DE_Wortliste_UTF8.txt` must stay in the project folder, which is the default working directory when running from NetBeans.

Type or paste German text into the upper text area. Use **AL**, **HS**, or **TS** to check it with one dictionary type, or **Check and compare** to run all three and see their elapsed times. The lower area lists each unknown word and its position. Correct the upper text and run the check again.

The checkers load the same UTF-8 word list at startup and share the analysis loop. Only the collection used to store the words differs. The comparison times cover finding and looking up words in the input. The window waits for each check to finish, so long texts can take a while with the `ArrayList`.

Words are sequences of letters, including German umlauts. Lookup first checks the exact spelling and capitalization. At the start of the text or after a period, question mark, or exclamation mark, an unknown capitalized word is also checked in lowercase. Punctuation (including hyphens) separates words. Each error stores the word and its starting character index in the text, counting from 0. A word absent from the supplied list is reported as unknown even if it is valid German. `MainFrame.form` contains the components made in the NetBeans GUI designer. `MainFrame` reads the input and displays the results from `SpellChecker`.
