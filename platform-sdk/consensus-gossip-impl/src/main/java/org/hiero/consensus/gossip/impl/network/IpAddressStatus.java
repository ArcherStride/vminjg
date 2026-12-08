// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.gossip.impl.network;

/**
 * Status for the Ip Address found by {@link Network}
 */
public enum IpAddressStatus {
    NO_IP_FOUND,
    ROUTER_UPNP_DISABLED,
    IP_FOUND
}
