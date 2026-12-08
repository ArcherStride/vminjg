// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
// SPDX-License-Identifier: Apache-2.0
package com.hedera.services.bdd.suites.contract.classiccalls;

import edu.umd.cs.findbugs.annotations.NonNull;
import java.util.Set;

public abstract class AbstractFailableStaticCall extends AbstractFailableCall {
    public AbstractFailableStaticCall(@NonNull Set<ClassicFailureMode> failureModes) {
        super(failureModes);
    }

    @Override
    public boolean staticCallOk() {
        return true;
    }
}
