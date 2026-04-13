package com.structures;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import static org.junit.jupiter.api.Assertions.*;

class BSTTest {
    private BST bst;

    @BeforeEach
    void setUp() {
        bst = new BST();
    }

    @Test
    void shouldInsertAndReturnBfsOrder() {
        //      5
        //   3     7
        bst.insert(5);
        bst.insert(3);
        bst.insert(7);

        List<Integer> result = StreamSupport.stream(bst.bfs().spliterator(), false)
                                            .collect(Collectors.toList());
        
        assertEquals(List.of(5, 3, 7), result);
    }

    @Test
    void shouldDeleteLeafNode() {
        //      10
        //   5
        bst.insert(10);
        bst.insert(5);
        bst.delete(5);

        List<Integer> result = StreamSupport.stream(bst.bfs().spliterator(), false)
                                            .collect(Collectors.toList());
        assertEquals(List.of(10), result);
    }

    @Test
    void shouldDeleteNodeWithOneChild() {
        //      10
        //   5      2
        bst.insert(10);
        bst.insert(5);
        bst.insert(2);
        
        bst.delete(5);

        List<Integer> result = StreamSupport.stream(bst.bfs().spliterator(), false)
                                            .collect(Collectors.toList());
        assertEquals(List.of(10, 2), result);
    }

    @Test
    void shouldDeleteNodeWithTwoChildren() {
        //         10
        //     5       15
        //          12    18
        bst.insert(10);
        bst.insert(5);
        bst.insert(15);
        bst.insert(12);
        bst.insert(18);

        bst.delete(15);

        List<Integer> result = StreamSupport.stream(bst.bfs().spliterator(), false)
                                            .collect(Collectors.toList());
        assertTrue(result.contains(18));
        assertFalse(result.contains(15));
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistentKey() {
        bst.insert(1);
        assertThrows(NoSuchElementException.class, () -> bst.delete(99));
    }
}