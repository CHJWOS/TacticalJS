// TacticalJS self-test.
//
// Copy this file to <instance>/kubejs/server_scripts/tacticaljs_selftest.js.
// Join a world, run /reload once, then check logs/kubejs/server.log for [TJS-TEST].
//
// Expected:
//   - throwableIndexLoad / meleeIndexLoad / consumableIndexLoad lines after /reload
//   - meleeAttack lines when attacking with an LR melee weapon
//   - throwableThrow lines when throwing an LR throwable
//
// If no indexLoad lines appear, move the three indexLoad handlers to a startup_scripts file:
// index events are available in both startup and server scripts.
//
// Flip the flags below to test cancellation and target filtering.

const TJS_TEST = {
    logIndexLoad: true,
    roundTripIndex: true,
    logActions: true,
    clearMeleeTargets: false,
    cancelMelee: false,
    cancelThrow: false,
    removeIndexId: '',
}

const indexCounts = { throwable: 0, melee: 0, consumable: 0 }

function testIndex(kind, event) {
    indexCounts[kind]++

    if (TJS_TEST.logIndexLoad) {
        console.info(`[TJS-TEST] ${kind}IndexLoad #${indexCounts[kind]} id=${event.id}`)
    }

    if (TJS_TEST.roundTripIndex) {
        const json = JSON.parse(event.json)
        event.setJson(JSON.stringify(json))
        console.info(`[TJS-TEST] ${kind}IndexLoad setJson round-trip ok id=${event.id}`)
    }

    if (TJS_TEST.removeIndexId && event.id.toString() === TJS_TEST.removeIndexId) {
        console.info(`[TJS-TEST] ${kind}IndexLoad removing id=${event.id}`)
        if (kind === 'throwable') event.removeThrowable()
        if (kind === 'melee') event.removeMelee()
        if (kind === 'consumable') event.removeConsumable()
    }
}

TJSServerEvents.throwableIndexLoad(event => {
    testIndex('throwable', event)
})
TJSServerEvents.meleeIndexLoad(event => {
    testIndex('melee', event)
})
TJSServerEvents.consumableIndexLoad(event => {
    testIndex('consumable', event)
})

TJSServerEvents.meleeAttack(event => {
    if (TJS_TEST.logActions) {
        console.info(`[TJS-TEST] meleeAttack entity=${event.entity} item=${event.equipmentId} action=${event.action.id} combo=${event.combo} targets=${event.rawTargets.length}`)
    }

    if (TJS_TEST.clearMeleeTargets) {
        event.rawTargets.clear()
        console.info('[TJS-TEST] meleeAttack targets cleared')
    }

    if (TJS_TEST.cancelMelee) {
        console.info('[TJS-TEST] meleeAttack cancelled')
        event.cancel()
    }
})

TJSServerEvents.throwableThrow(event => {
    if (TJS_TEST.logActions) {
        console.info(`[TJS-TEST] throwableThrow entity=${event.entity} item=${event.equipmentId} index=${event.index.id}`)
    }

    if (TJS_TEST.cancelThrow) {
        console.info('[TJS-TEST] throwableThrow cancelled')
        event.cancel()
    }
})

console.info('[TJS-TEST] self-test script loaded')
