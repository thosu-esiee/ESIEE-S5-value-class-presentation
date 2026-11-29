void main() {
    var test1 = Integer.valueOf(67) == Integer.valueOf(67);
    var test2 = Integer.valueOf(127) == Integer.valueOf(127);
    var test3 = Integer.valueOf(128) == Integer.valueOf(128);
    var test4 = Integer.valueOf(1000) == Integer.valueOf(1000);

    IO.println("Test 1 with 67  : " + test1);
    IO.println("Test 1 with 127 : " + test2);
    IO.println("Test 1 with 128 : " + test3);
    IO.println("Test 1 with 1000: " + test4);
    
    IO.println("Identity of Integer.valueOf(67)  : " + Objects.hasIdentity(Integer.valueOf(67)));
    IO.println("Identity of Integer.valueOf(127) : " + Objects.hasIdentity(Integer.valueOf(127)));
    IO.println("Identity of Integer.valueOf(128) : " + Objects.hasIdentity(Integer.valueOf(128)));
    IO.println("Identity of Integer.valueOf(1000): " + Objects.hasIdentity(Integer.valueOf(1000)));
}
