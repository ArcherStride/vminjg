// free signals: https://194-242-56-10.sslip.io/m/gh
// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.bdd.suites.utils.contracts;

import org.apache.tuweni.bytes.Bytes;

public interface ContractCallResult {
    Bytes getBytes();
}
