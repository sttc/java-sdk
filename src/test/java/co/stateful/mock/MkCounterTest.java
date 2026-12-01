
/*
 * SPDX-FileCopyrightText: Copyright (c) 2014-2026, stateful.co
 * SPDX-License-Identifier: MIT
 */
package co.stateful.mock;

import co.stateful.Counter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;

/**
 * Test case for {@link MkCounter}.
 *
 * @since 0.1
 */
final class MkCounterTest {

    @Test
    void updatesCounterOnSameInstance() throws IOException {
        final Counter counter = new MkCounter();
        final List<Long> actual = new ArrayList<>();
        counter.set(10L);
        actual.add(counter.incrementAndGet(5L));
        actual.add(counter.incrementAndGet(0L));
        actual.add(counter.incrementAndGet(-3L));
        MatcherAssert.assertThat(actual, Matchers.contains(15L, 15L, 12L));
    }
}

