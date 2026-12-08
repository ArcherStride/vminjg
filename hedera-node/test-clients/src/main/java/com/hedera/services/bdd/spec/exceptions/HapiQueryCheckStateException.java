// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.bdd.spec.exceptions;

public class HapiQueryCheckStateException extends IllegalStateException {
    public HapiQueryCheckStateException(String msg) {
        super(msg);
    }
}
