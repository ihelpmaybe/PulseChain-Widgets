package com.ihelpmaybe.hexcountdown

import android.content.Context
import android.util.Log
import com.google.android.gms.wearable.CapabilityClient
import com.google.android.gms.wearable.MessageClient
import com.google.android.gms.wearable.Wearable

/** Push the phone stake snapshot to a paired Hex Countdown Wear app. */
object StakeBridge {
    private const val TAG = "HexCountdownBridge"

    fun pushToWatch(context: Context, snap: SnapshotCache? = StakeStore.load(context)) {
        val app = context.applicationContext
        val payload = StakeWire.encode(snap)
        Wearable.getCapabilityClient(app)
            .getCapability(StakeWire.CAPABILITY_WATCH, CapabilityClient.FILTER_REACHABLE)
            .addOnSuccessListener { info ->
                val nodes = info.nodes
                if (nodes.isEmpty()) {
                    Log.i(TAG, "No reachable watch with ${StakeWire.CAPABILITY_WATCH}")
                    return@addOnSuccessListener
                }
                val messages = Wearable.getMessageClient(app)
                nodes.forEach { node ->
                    messages
                        .sendMessage(node.id, StakeWire.PATH_PUSH, payload)
                        .addOnSuccessListener {
                            Log.i(TAG, "Pushed snapshot to ${node.displayName}")
                        }
                        .addOnFailureListener { err ->
                            Log.w(TAG, "Push failed to ${node.displayName}: ${err.message}")
                        }
                }
            }
            .addOnFailureListener { err ->
                Log.w(TAG, "Capability lookup failed: ${err.message}")
            }
    }

    fun replySnapshot(context: Context, nodeId: String, messages: MessageClient) {
        val payload = StakeWire.encode(StakeStore.load(context))
        messages
            .sendMessage(nodeId, StakeWire.PATH_PUSH, payload)
            .addOnFailureListener { err ->
                Log.w(TAG, "Reply push failed: ${err.message}")
            }
    }
}
