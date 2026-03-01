public uc4  {
    public static void main(String[] args) {
       (7)
        String[] lines = new String[7];

        // 2. Populate each index using String.join()
        // We join the parts of the 'O' and the 'S' with a space in between
        lines[0] = String.join(" ", "   *** ", "    ***** ");
        lines[1] = String.join(" ", " **   ** "," **      ");
        lines[2] = String.join(" ", " **   **", "**       ");
        lines[3] = String.join(" ", " **   **", "  ***** ");
        lines[4] = String.join(" ", " **   **", "      **");
        lines[5] = String.join(" ", " **   ** ", "**   **");
        lines[6] = String.join(" ", "  *** ", "    ***** ");

        // 3. Use a for-each loop to iterate through the array and print each line
        for (String line : lines) {
            System.out.println(line);
        }
    }
}