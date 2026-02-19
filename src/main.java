
public class University {
    String universityName;
    String location;

    University(String universityName, String location) {
        this.universityName = universityName;
        this.location = location;
    }

    class Department {
        String deptName;
        String hodName;

        Department(String deptName, String hodName) {
            this.deptName = deptName;
            this.hodName = hodName;
        }

        void display() {
            System.out.println(universityName);
            System.out.println(location);
            System.out.println(deptName);
            System.out.println(hodName);
        }
    }

    public static void main(String[] args) {
        University u = new University("KIIT", "Bhubaneswar");
        University.Department d = u.new Department("CSE", "Dr.X");
        d.display();
    }
}
