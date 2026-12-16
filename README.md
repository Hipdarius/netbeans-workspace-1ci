# 1CI · Programming study desk

**Classroom exercises, study references and timed mock exams.**

Science de la programmation · 2026/27 · Java & NetBeans

[Start studying](docs/STUDY_GUIDE.md) · [Coverage & checks](docs/REVIEW.md) · [Run the checks](scripts/verify-study.ps1) · [Mock exams](#timed-mock-exams)

---

## Classroom projects

| Project | What to revise |
| :--- | :--- |
| [H2–H4 MyList](H02_H4_MyListClass/) | Integer nodes, traversal, insertion, removal, selection sort, binary search on a sorted list, reverse and a cached tail |
| [H5 Words Stats](H05_WordStatsClass/) | HashMap and ArrayList counting, nested-loop sort and NetBeans events |
| [H6 Vectors](H06_Vectors/STUDY.md) | Shapes, mouse events, drawing order and persistence |
| [H7 Performance Tests](H07_PerformanceTests/) | Arrays, collections and linear searches |
| [H8 Spell Checker](H08_SpellChecker/) | German spell checking with ArrayList, HashSet and TreeSet, word positions and timing comparisons |
| [H9 Dictionary](H09_Dictionary/) | German–French translation with HashMap, TreeMap and TreeSet, multiple translations and capitalization |
| [H11 Power](H11_Power/) | Recursive powers with zero, positive and negative exponents |
| [H12 GCD](H12_GCD/) | Euclid's recursive greatest common divisor algorithm |
| [H14 Sierpinski Triangle](H14_SierpinskiTriangle/) | Recursive graphics, side midpoints, ArrayList of white Polygons and triangle counts |
| [H15 Koch Curve](H15_Koch/) | Recursive line drawing, division into thirds, equilateral triangle peaks and Graphics2D |
| [H19 File Search](H19_FileSearch/) | File name matching, directory traversal, optional recursion and NetBeans button events |

### Recursion exercises

H11 and H12 print their example results in NetBeans Output. H14 opens a Swing
window: use the depth slider (0–10) with the mouse or keyboard to redraw the
Sierpinski triangle. The drawing starts with one large blue triangle. Each
recursive call finds the three side midpoints, adds the white middle triangle
to an `ArrayList<Polygon>` and repeats in the top, left and right corners.
At depth 0, recursion returns an empty list. `Graphics2D.fillPolygon` paints
the large blue triangle once, then paints the stored white triangles over it.
The slider snaps to integer ticks so each position selects a recursion depth.

The panel displays the selected depth, a recursively calculated triangle count
and a blue triangle count that increases by two for each white cutout.
At depth `n`, both counts
are `3^n` (1, 3, 9, 27, …). Drawing follows the selected depth even when triangles
become smaller than a pixel; depth 10 stores 29,524 white triangles.

H14 also includes [TriangleAlternative.java](H14_SierpinskiTriangle/src/h14_SierpinskiTriangle/TriangleAlternative.java),
based on Maurice's approach. It recursively draws the three corner triangles
using midpoint coordinates and fills them blue at depth 0, leaving the middle
empty. It uses coordinate arrays instead of a polygon list and is kept as an
unused reference; `DrawPanel` still uses `SierPinskiTriangle`.

H15 draws the Koch curve in a Swing window with a depth slider. Each recursive
step divides a segment into thirds and replaces the middle third with the two
sides of an equilateral triangle. Four recursive calls repeat this process;
at depth 0, `Graphics2D` draws a `Line2D.Double`. Depth 1 produces four segments,
depth 2 produces sixteen, and depth `n` produces `4^n` segments. The slider's
`stateChanged` handler updates the drawing, with depth 1 selected initially.

H19 searches file names for the text entered in its second box. Type a directory
in the first box or choose one with **Browse**, select **Recursive search** to
include subdirectories, then click **Search** or press Enter in the search box.
Matching is case-sensitive, and the results box displays full file paths.
An empty search text matches all files in the selected search scope.
`MainFrame` uses the classroom `FileUtils.getFilesInFolder` method, which keeps
an `ArrayList<File>` of items to check and returns an `ArrayList<File>` of matches.
The same class includes `getFilesInFolderRecursive`, a second classroom version
that calls itself for subdirectories and combines the returned lists with `addAll`.
The original `FileSearch` is kept in the `h19_filesearch.alternative` package
as a reference. It uses recursive calls and returns formatted text.
`MainFrame` contains the NetBeans `actionPerformed` handlers and the default
NetBeans main method. Open its **Design** tab to edit the controls and layout.
Both input fields grow horizontally, and the results area grows in both directions
when the window is resized.

Original class material is organized under [ClassDocuments](ClassDocuments/),
including [course notes](ClassDocuments/Course/), [exercises](ClassDocuments/Exercises/)
and [exam material](ClassDocuments/Exam/).

## Timed mock exams

The `Z` prefix identifies two-part SCIPR practice exams with NetBeans starters.
Each exam lasts 180 minutes and is worth 60 points. Allow up to 35 minutes for
the modelling paper. Modelling is worth 11 points in Z1 and Z2, and 15 points
in Z3. Open the implementation paper after finishing modelling.

| Exam | Practice focus |
| :--- | :--- |
| [Z1 · Board Game Club Desk](Z1_BoardGameClubDesk/) | Linked lists, JSON, collections, board graphics, search and recursion |
| [Z2 · Museum Crate Planner](Z2_MuseumCratePlanner/) | Recursive tree operations, nested manifests and Swing integration |
| [Z3 · DomeDesk](Z3_DomeDesk/) | Ordered node insertion, selection sort, single-dome scheduling, group counts and file handling |

Each exam folder links to both papers and a downloadable starter ZIP. You can
also open each project folder directly in NetBeans. Press **F6** before
starting the timer to check that the starter launches, then close the window
and leave the source tabs closed until you finish modelling.

## Open and run

1. Use a JDK; **JDK 23** matches the existing classroom projects and the checked environment.
2. In NetBeans, choose **File → Open Project** and select a project folder from the table.
3. Choose **Run Project (F6)**. H2–H6, H8, H9, H14, H15 and H19 open windows. H7, H11, H12 and the supplementary linked-list examples print in Output.
4. Read the project's README where available and the [study guide](docs/STUDY_GUIDE.md) alongside its source.

Each project is independent. Projects that use Gson bundle the JAR and its license in `lib/`.
The classroom MyList project targets Java 23. The X4–X7 references use Java 11-compatible source. Runnable JARs using Gson need their accompanying `dist/lib/` folder.

From a project directory, with Ant on your PATH:

```text
ant jar
java -jar dist/PROJECT_NAME.jar
```

### Verify the study set

From the repository root in PowerShell:

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File scripts/verify-study.ps1
```

The default checks cover H2–H4, H5, H6 and H7. To compile every source project,
including H8, H9, H11, H12, H14, H15 and H19, and run all available regression tests:

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File scripts/verify-study.ps1 -AllProjects
```

The script exits with an error when compilation or a test fails. It does not open GUI windows.
The [study guide](docs/STUDY_GUIDE.md) and [coverage report](docs/REVIEW.md) contain
revision notes and earlier verification evidence; the classroom table above also
includes the more recent exercises.

## Extra practice and AI-supported references

| Project | Purpose and current scope |
| :--- | :--- |
| [X4_H2_LinkedList](X4_H2_LinkedList/) | AI-supported H2 reference matching the Object-based UML. |
| [X5_H3_LinkedListContinued](X5_H3_LinkedListContinued/) | AI-supported H3 reference, extending H2. |
| [X6_H4_LinkedListImproved](X6_H4_LinkedListImproved/) | AI-supported H4 reference with a last pointer and cached size. |
| [X7_H1_TelephoneBook](X7_H1_TelephoneBook/) | AI-supported telephone book. The repository history does not contain a classroom H1. |
| [X1_PrintDeskMock](X1_PrintDeskMock/) | Unfinished mock test: TODOs intentionally remain for practice. |
| [X2_OrbitPatrolMock](X2_OrbitPatrolMock/) | Shooter mock test with linked-list and persistence regression checks. |
| [X3_WordStatsAI](X3_WordStatsAI/) | Alternative AI-made H5, with different token rules and library sorting. Study the class version first. |

The older **2CI** repository contains `H1_CryptoBox` and `H3_AsteroidDrawer`.
Those names refer to a different exercise series and do not satisfy this sheet's H1 and H3.
`JSON_test` contains only local NetBeans private settings, not a source project.

## Repository conventions

- `src/`: readable code; `.form` files stay beside GUI-builder sources.
- `test/`: executable regression checks without a test-framework dependency.
- `nbproject/` and `build.xml`: portable NetBeans/Ant setup.
- `docs/`: revision notes, coverage and verification evidence.
- `build/`, `dist/`, private IDE settings and personal `phonebook.json` data are not committed.

The existing repository permits reuse of its project code. Bundled third-party libraries retain their own licenses; see `lib/LICENSE-Gson.txt` in each new JSON-using project.
