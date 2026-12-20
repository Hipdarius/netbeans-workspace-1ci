import java.awt.Point;
import java.util.ArrayList;
import java.util.HashSet;
public class Checks {
    private static int passed,total;
    private static void check(String name, boolean ok) { total++; if(ok) passed++; System.out.println((ok?"PASS ":"TODO ")+name); }
    private static boolean valid(Maze m, ArrayList<Point> p) {
        if(p.isEmpty() || !p.get(0).equals(new Point(0,0)) || !p.get(p.size()-1).equals(new Point(m.cols()-1,m.rows()-1))) return false;
        if(new HashSet<>(p).size()!=p.size()) return false;
        for(int i=0;i<p.size();i++) {
            Point a=p.get(i); if(a.x<0||a.y<0||a.x>=m.cols()||a.y>=m.rows()||m.isWall(a.y,a.x)) return false;
            if(i>0) { Point b=p.get(i-1); if(Math.abs(a.x-b.x)+Math.abs(a.y-b.y)!=1) return false; }
        }
        return true;
    }
    public static void main(String[] args) {
        passed=total=0;
        Maze m=new Maze(1,1);
        check("free singleton reachable",m.hasPath(0,0));
        check("free singleton path",valid(m,m.findOnePath(0,0)));
        check("free singleton count",m.countPaths(0,0)==1);
        m.setWall(0,0,true); check("blocked singleton",!m.hasPath(0,0)&&m.countPaths(0,0)==0&&m.findAllPaths(0,0).isEmpty());
        m=new Maze(2,2); check("2x2 has two paths",m.countPaths(0,0)==2);
        check("repeat count restores marks",m.countPaths(0,0)==2);
        m=new Maze(3,3); check("open 3x3 has 12 paths",m.countPaths(0,0)==12);
        m.setWall(0,2,true); m.setWall(2,0,true); m.setWall(2,1,true);
        check("shared junction has 2 paths",m.countPaths(0,0)==2);
        check("first path legal",valid(m,m.findOnePath(0,0)));
        ArrayList<ArrayList<Point>> all=m.findAllPaths(0,0);
        boolean legal=all.size()==2 && all.get(0)!=all.get(1) && !all.get(0).equals(all.get(1));
        for(ArrayList<Point> path:all) legal &= valid(m,path);
        check("two independent legal routes",legal);
        m.setWall(1,2,true); check("shared exit blocked",!m.hasPath(0,0)&&m.countPaths(0,0)==0);
        m.setWall(1,2,false); check("reopened exit",m.hasPath(0,0)&&m.countPaths(0,0)==2);
        check("outside bounds",!m.hasPath(-1,0)&&m.countPaths(0,3)==0);
        System.out.println(passed+" / "+total+" checks passed");
    }
}
