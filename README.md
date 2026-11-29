# Value class presentation

Author : Anaïs Aoucher, Théo Constant

## Identity test

```shell
/opt/jdk-28/bin/javac --release 28 IdentityTest.java
/opt/jdk-28/bin/java IdentityTest
/opt/jdk-28/bin/java --enable-preview IdentityTest
```

## Value class test

```
./run-demo
/opt/jdk-28/bin/java --enable-preview -XX:-UseCompactObjectHeaders -Xmx2g ValueClassTest.java point-identity
```
