// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.io;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String path) {
        super(String.format("Resource not found in path: %s\n", path));
    }
}
