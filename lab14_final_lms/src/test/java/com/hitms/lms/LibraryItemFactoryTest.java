package com.hitms.lms;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LibraryItemFactoryTest {

    @Test
    void createsMagazineWithThreeDayLoan() {
        LibraryItem item = LibraryItemFactory.createLibraryItem("magazine", "Time", "M-208");
        assertInstanceOf(Magazine.class, item);
        assertEquals(3, item.getLoanPeriodDays());
    }

    @Test
    void unknownTypeIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> LibraryItemFactory.createLibraryItem("cassette", "Greatest Hits", "C-001"));
    }
}
