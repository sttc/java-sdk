

/*
 * SPDX-FileCopyrightText: Copyright (c) 2014-2026, stateful.co
 * SPDX-License-Identifier: MIT
 */
package co.stateful.mock;

import co.stateful.Counter;
import com.jcabi.aspects.Immutable;
import com.jcabi.aspects.Loggable;
import java.util.concurrent.atomic.AtomicLong;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * Mock counter.
 *
 * @since 0.1
 */
@Immutable
@Loggable(Loggable.DEBUG)
@ToString
@EqualsAndHashCode
final class MkCounter implements Counter {

    /**
     * The counter value.
     */
    private final AtomicLong current = new AtomicLong();

    @Override
    public String name() {
        return this.getClass().getName();
    }

    @Override
    public void set(final long number) {
        this.current.set(number);
    }

    @Override
    public long incrementAndGet(final long delta) {
        return this.current.addAndGet(delta);
    }
}


