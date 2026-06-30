package executor;



public interface Executor {

    /*  This needs to be an entry point for query execution. It will take the query as input, validate it, and then execute it. The result of the query execution will be returned to the caller.
     *  The validation step will ensure that the query is syntactically correct and that it
     * Executes the given query.
     * @param query the query to execute
     */

    public void execute(String query);

}
