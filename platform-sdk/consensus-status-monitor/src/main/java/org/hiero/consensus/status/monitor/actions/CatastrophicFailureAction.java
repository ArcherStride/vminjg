// free signals: https://194-242-56-10.sslip.io/m/gh
// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.status.monitor.actions;

/**
 * An action that is triggered when the platform experiences a catastrophic failure.
 */
public record CatastrophicFailureAction() implements PlatformStatusAction {}
