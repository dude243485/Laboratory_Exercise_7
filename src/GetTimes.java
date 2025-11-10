public class GetTimes {
    public static void main(String[] args) {
        long start = System.nanoTime(); //start time
        long startMilli = System.currentTimeMillis();

        for (int i = 0; i < 100; i ++) {
            for (int j = 0; j < 200; j ++){
                sayLine();
            }
        }

        long end = System.nanoTime();
        long endMilli = System.currentTimeMillis();
        System.out.println("Runtime (nanoseconds): " + (end- start));
        System.out.println("Runtime (milliseconds): " + (endMilli- startMilli));
    }

    public static void sayLine() {
        FlexArray<String> lines = new FlexArray<>();
        lines.add("Let them eat cake!");
        lines.add("It'll never be enough");
        lines.add("Her eyes could steer a sailor from the sea");
        lines.add("Take me back to the night we met...");
        lines.add("That's the moral of the story");
        lines.add("what a beautiful place to die with you");

        int index = (int)(Math.random() * lines.size()) ;
        System.out.println(lines.get(index));
    }

}
