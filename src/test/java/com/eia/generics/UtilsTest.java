package com.eia.generics;
import com.eia.generics.methods.Utils; import org.junit.jupiter.api.Test;
import java.util.*; import static org.junit.jupiter.api.Assertions.*;
public class UtilsTest {
  @Test void max_finds_max(){ assertEquals(9, Utils.max(Arrays.asList(5,9,1))); }
  @Test void arrayToList_converts(){ Integer[] a={1,2}; assertEquals(Arrays.asList(1,2), Utils.arrayToList(a)); }
}