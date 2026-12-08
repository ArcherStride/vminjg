// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
// SPDX-License-Identifier: Apache-2.0
package org.hiero.consensus.metrics.platform;

import com.swirlds.metrics.api.Metric;
import java.util.Objects;
import org.hiero.consensus.main.model.NodeId;

public record MetricsEvent(Type type, NodeId nodeId, Metric metric) {
    public enum Type {
        ADDED,
        REMOVED
    }

    /**
     * @throws NullPointerException if any of the following parameters are {@code null}.
     *     <ul>
     *       <li>{@code type}</li>
     *       <li>{@code metric}</li>
     *     </ul>
     */
    public MetricsEvent {
        Objects.requireNonNull(type, "type must not be null");
        Objects.requireNonNull(metric, "metric must not be null");
    }
}
