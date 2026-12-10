package com.ihelpmaybe.hexcountdown.wear

import android.content.Context
import android.util.Log
import com.google.android.gms.wearable.CapabilityClient
import com.google.android.gms.wearable.Wearable
import com.ihelpmaybe.hexcountdown.StakeWire

/** Ask the phone for its current stake snapshot. */
object StakePull {
    private const val TAG = "HexCountdownWear"

    fun requestFromPhone(context: Context) {
        val app = context.applicationContext
        Wearable.getCapabilityClient(app)
            .getCapability(StakeWire.CAPABILITY_PHONE, CapabilityClient.FILTER_REACHABLE)
            .addOnSuccessListener { info ->
                val nodes = info.nodes
                if (nodes.isEmpty()) {
                    Log.i(TAG, "No reachable phone with ${StakeWire.CAPABILITY_PHONE}")
                    return@addOnSuccessListener
                }
                val messages = Wearable.getMessageClient(app)
                nodes.forEach { node ->
                    messages
                        .sendMessage(node.id, StakeWire.PATH_REQUEST, ByteArray(0))
                        .addOnFailureListener { err ->
                            Log.w(TAG, "Request failed: ${err.message}")
                        }
                }
            }
            .addOnFailureListener { err ->
                Log.w(TAG, "Phone capability lookup failed: ${err.message}")
            }
    }
}
