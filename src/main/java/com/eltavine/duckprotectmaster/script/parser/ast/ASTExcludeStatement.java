package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.config.HiddenOptionFlags;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectProcessingException;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.script.DuckProtectScriptTokenMgrError;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptParseException;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptParser;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;
import com.eltavine.duckprotectmaster.util.DuckProtectStringUtils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringReader;
import java.util.List;

public class ASTExcludeStatement extends ParameterListStatement {
    public static ParameterListStatement parseDefaultExcludes(String string, ScriptEnvironment scriptEnvironment1) throws DuckProtectException, IOException {
        BufferedReader bufferedReader = new BufferedReader(new StringReader(string));

        try {
            DuckProtectScriptParser duckprotectScriptParser = new DuckProtectScriptParser(bufferedReader);
            DuckProtectScriptSimpleNode duckprotectScriptSimpleNode = duckprotectScriptParser.DefaultExcludeInput();
            duckprotectScriptSimpleNode.execute(null, scriptEnvironment1);
            return ((ASTDefaultExcludeInput) duckprotectScriptSimpleNode).getParameterListStatement();
        } catch (DuckProtectScriptParseException duckprotectScriptParseException) {
            throw new DuckProtectProcessingException(duckprotectScriptParseException.toString());
        } catch (DuckProtectScriptTokenMgrError duckprotectScriptTokenMgrError) {
            throw new DuckProtectProcessingException(duckprotectScriptTokenMgrError.toString());
        }
    }

    @Override
    public void printStartMessage(Object object) {
        PrintWriter printWriter = ((ScriptEnvironment) object).getLogWriter();
        String string = DuckProtectScriptSimpleNode.getTimestampPrefix() + " Setting exclusions...";
        printWriter.println(string);
        System.out.println(string);
    }

    public static String formatExcludeStatement(List list1, int ba) {
        int bb = list1.size();
        if (bb > 0) {
            String string = DuckProtectStringUtils.pad("", 76, ba, 32);
            StringBuffer stringBuffer = new StringBuffer(100);
            stringBuffer.append(HiddenOptionFlags.LINE_SEPARATOR + DuckProtectStringUtils.pad("exclude", 76, ba, 32));

            for (int i = 0; i < bb; i++) {
                String string1 = (String) list1.get(i);
                if (i > 0) {
                    stringBuffer.append(string);
                }

                stringBuffer.append(string1);
                if (i < bb - 1) {
                    stringBuffer.append(" and" + HiddenOptionFlags.LINE_SEPARATOR);
                } else {
                    stringBuffer.append(";" + HiddenOptionFlags.LINE_SEPARATOR);
                }
            }

            return stringBuffer.toString();
        } else {
            return null;
        }
    }

    @Override
    public void executeStatement(Object object, Object object1, Object object2, Object object3) throws DuckProtectException, IOException {
        int bc = (Integer) object3;
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object;
        int bb = (Integer) object2;
        int ba = (Integer) object1;
        scriptEnvironment1.addExcludeStatement(this);
        this.printMessageSummary(scriptEnvironment1, ba, bb, bc, "while executing");
    }

    public ASTExcludeStatement() {
        super(14);
    }

    @Override
    public String getStatementName() {
        return "exclude";
    }
}
