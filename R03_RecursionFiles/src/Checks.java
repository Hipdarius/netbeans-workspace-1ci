import java.nio.file.*;
import java.io.File;
import java.util.*;
public class Checks {
    static void check(String n,boolean ok){System.out.println((ok?"PASS ":"TODO ")+n);}
    public static void main(String[] args) throws Exception {
        check("power zero",Exercises.power(7,0)==1); check("power positive",Exercises.power(2,5)==32);
        check("power negative",Exercises.power(2,-3)==.125); check("gcd",Exercises.gcd(54,24)==6);
        check("gcd base",Exercises.gcd(15,0)==15);
        Path dir=Files.createTempDirectory("scipr-files-");
        Path nested=Files.createDirectory(dir.resolve("nested"));
        Path a=Files.writeString(dir.resolve("notes.txt"),"test"), b=Files.writeString(nested.resolve("notes2.txt"),"test"), c=Files.writeString(dir.resolve("other.csv"),"a,b");
        try {
            check("nonrecursive",new HashSet<>(Exercises.search(dir.toFile(),"notes",false)).equals(Set.of(a.toFile())));
            check("recursive",new HashSet<>(Exercises.search(dir.toFile(),"notes",true)).equals(Set.of(a.toFile(),b.toFile())));
            check("empty query finds all files",Exercises.search(dir.toFile(),"",true).size()==3);
            check("missing directory returns empty",Exercises.search(dir.resolve("missing").toFile(),"",true).isEmpty());
        } finally { Files.deleteIfExists(a); Files.deleteIfExists(b); Files.deleteIfExists(c); Files.deleteIfExists(nested); Files.deleteIfExists(dir); }
    }
}
