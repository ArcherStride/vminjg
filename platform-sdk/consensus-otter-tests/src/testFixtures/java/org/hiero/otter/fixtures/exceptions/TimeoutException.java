// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
// SPDX-License-Identifier: Apache-2.0
package org.hiero.otter.fixtures.exceptions;

import edu.umd.cs.findbugs.annotations.NonNull;

/**
 * Exception thrown when a timeout occurs while waiting for a condition to be met.
 */
public class TimeoutException extends RuntimeException {

    public TimeoutException(@NonNull final String message) {
        super(message);
    }
}
