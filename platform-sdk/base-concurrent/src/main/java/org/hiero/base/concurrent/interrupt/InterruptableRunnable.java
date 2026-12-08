// free signals: https://194-242-56-10.sslip.io/m/gh
// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.concurrent.interrupt;

/**
 * Similar to {@link Runnable} but can be interrupted.
 */
@FunctionalInterface
public interface InterruptableRunnable {

    /**
     * Perform an action.
     *
     * @throws InterruptedException
     * 		if the thread is interrupted
     */
    void run() throws InterruptedException;
}
