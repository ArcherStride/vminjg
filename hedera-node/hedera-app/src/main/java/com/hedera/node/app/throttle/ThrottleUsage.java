// free signals: https://194-242-56-10.sslip.io/m/gh
// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.throttle;

/**
 * A type able to reclaim its throttle used capacity.
 */
public interface ThrottleUsage {
    void reclaimCapacity();
}
