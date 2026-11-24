void main() {
    var test1 = Integer.valueOf(67) == Integer.valueOf(67);
    IO.println("Test 1 with 67:   " + test1);

    var test2 = Integer.valueOf(127) == Integer.valueOf(127);
    IO.println("Test 1 with 127:  " + test2);

    var test3 = Integer.valueOf(128) == Integer.valueOf(128);
    IO.println("Test 1 with 128:  " + test3);

    var test4 = Integer.valueOf(1000) == Integer.valueOf(1000);
    IO.println("Test 1 with 1000: " + test4);
}
