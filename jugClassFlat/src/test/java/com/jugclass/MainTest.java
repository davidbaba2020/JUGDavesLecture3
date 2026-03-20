package com.jugclass;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import java.util.stream.*;
import java.util.function.*;

@DisplayName("jugClassFlat Tests")
class MainTest {

    @Test void testMaxValueInt()    { assertEquals(3,     Main.maxValue(1, 2, 3)); }
    @Test void testMaxValueDouble() { assertEquals(3.3,   Main.maxValue(1.1, 2.2, 3.3), 1e-9); }
    @Test void testMaxValueString() { assertEquals("Audi",Main.maxValue("Audi","Acura","Aston Martin")); }
    @Test void testReverseInPlace() { int[] a={1,2,3,4,5}; Main.reverseInPlace(a); assertArrayEquals(new int[]{5,4,3,2,1},a); }
    @Test void testRotateRight()    { int[] a={1,2,3,4,5,6,7}; Main.rotateRight(a,3); assertArrayEquals(new int[]{5,6,7,1,2,3,4},a); }
    @Test void testTwoSum()         { assertArrayEquals(new int[]{0,1}, Main.twoSum(new int[]{2,7,11,15},9)); }
    @Test void testSecondLargest()  { assertEquals(34, Main.secondLargest(new int[]{12,35,1,10,34,1})); }
    @Test void testClamp()          { assertEquals(10, (int)Main.clamp(15,1,10)); assertEquals(5,(int)Main.clamp(5,1,10)); assertEquals(1,(int)Main.clamp(-3,1,10)); }
    @Test void testDoubleAll()      { int[] a={1,2,3}; Main.doubleAll(a); assertArrayEquals(new int[]{2,4,6},a); }

    @Test void testFilterStream()   { assertEquals(List.of(2,4,6,8,10), IntStream.rangeClosed(1,10).boxed().filter(n->n%2==0).collect(Collectors.toList())); }
    @Test void testReduceSum()      { assertEquals(5050, IntStream.rangeClosed(1,100).reduce(0,Integer::sum)); }
    @Test void testGroupingBy()     { record S(String n, String m){} List<S> ss=List.of(new S("A","CS"),new S("B","Math"),new S("C","CS")); Map<String,List<S>> g=ss.stream().collect(Collectors.groupingBy(S::m)); assertEquals(2,g.get("CS").size()); }
    @Test void testOptional()       { assertEquals("default", Optional.<String>empty().orElse("default")); assertEquals(5, Optional.of("Hello").map(String::length).orElse(0)); }
}
