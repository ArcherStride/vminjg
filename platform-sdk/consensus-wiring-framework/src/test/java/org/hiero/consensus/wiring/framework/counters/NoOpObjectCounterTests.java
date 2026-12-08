// free signals: https://194-242-56-10.sslip.io/m/gh
// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.wiring.framework.counters;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NoOpObjectCounterTests {

    /**
     * The most important part of the no-op implementation is that it doesn't throw exceptions.
     */
    @Test
    void noThrowingTest() {
        final NoOpObjectCounter counter = NoOpObjectCounter.getInstance();

        counter.onRamp();
        counter.attemptOnRamp();
        counter.forceOnRamp();
        counter.offRamp();
        counter.waitUntilEmpty();
        assertEquals(-1, counter.getCount());
    }
}
