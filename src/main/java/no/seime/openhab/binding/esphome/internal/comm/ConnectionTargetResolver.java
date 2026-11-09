/**
 * Copyright (c) 2023 Contributors to the Seime Openhab Addons project
 * <p>
 * See the NOTICE file(s) distributed with this work for additional
 * information.
 * <p>
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0
 * <p>
 * SPDX-License-Identifier: EPL-2.0
 */
package no.seime.openhab.binding.esphome.internal.comm;

import org.eclipse.jdt.annotation.NonNullByDefault;

/**
 * Holds the resolved address and display information for a connection.
 *
 * @author Arne Seime - Initial contribution
 */
@NonNullByDefault
public class ConnectionTargetResolver {

    /**
     * @param connectHost the host to open the connection to
     * @param ipAddress the IP address the device is reached at
     * @param logTarget describes the target in log messages
     * @param statusTarget describes the target in the Thing status
     * @param cacheLastKnownIpAddress whether the IP address should be remembered as fallback for later connections;
     *            false when a literal IP address is configured
     */
    public record ResolvedConnectionTarget(String connectHost, String ipAddress, String logTarget, String statusTarget,
            boolean cacheLastKnownIpAddress) {
    }
}
