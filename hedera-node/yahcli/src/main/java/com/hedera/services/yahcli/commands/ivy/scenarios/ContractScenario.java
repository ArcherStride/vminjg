// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.yahcli.commands.ivy.scenarios;

public class ContractScenario {
    public static String NOVEL_CONTRACT_NAME = "Novel";
    public static String PERSISTENT_CONTRACT_NAME = "Multipurpose";
    public static String DEFAULT_CONTRACT_INITCODE = "Multipurpose.bin";
    public static int DEFAULT_LUCKY_NUMBER = 42;

    PersistentContract persistent;

    public PersistentContract getPersistent() {
        return persistent;
    }

    public void setPersistent(PersistentContract persistent) {
        this.persistent = persistent;
    }
}
