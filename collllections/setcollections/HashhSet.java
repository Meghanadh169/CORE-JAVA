    import java.util.HashSet;
    import java.util.Set;

    public class HashhSet{
        public static void main(String[] args) {
            Set<String> names = new HashSet<>();
            names.add("Alice");
            names.add("Bob");
            names.add("Alice"); // This duplicate will be ignored
            System.out.println(names); // Output might be [Bob, Alice] or [Alice, Bob]
        }
    }