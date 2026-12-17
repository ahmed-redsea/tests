// description: remove every waiting build from the queue (DRY=false to really do it)
// arg: DRY  default true  true = only list them
def q = Jenkins.get().queue
def items = q.items
items.each { println "${it.id}  ${it.task.fullDisplayName}  waiting since ${new Date(it.inQueueSince)}" }
if (!items) { println 'the queue is empty'; return }
if ((args.DRY ?: 'true').toBoolean()) { println "${items.size()} item(s); run with DRY=false to remove them"; return }
items.each { q.cancel(it) }
println "removed ${items.size()} item(s)"
