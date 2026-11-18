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
import java.io.StringReader;
import java.util.List;

public class ASTObfuscateReferencesIncludeStatement extends ContainedInStatementBase {
    @Override
    public String getStatementName() {
        return "obfuscateReferencesInclude";
    }

    public ASTObfuscateReferencesIncludeStatement() {
        super(31);
    }

    @Override
    public void executeStatement(Object object, Object object1, Object object2, Object object3) throws DuckProtectException, IOException {
        int bc = (Integer) object1;
        int bb = (Integer) object2;
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object;
        int ba = (Integer) object3;
        scriptEnvironment1.addObfuscateReferencesIncludeStatement(this);
        this.printMessageSummary(scriptEnvironment1, bc, bb, ba, "while executing");
    }

    @Override
    public void printStartMessage(Object object) {
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object;
        String string = DuckProtectScriptSimpleNode.getTimestampPrefix() + " Setting obfuscate reference inclusions...";
        scriptEnvironment1.getLogWriter().println(string);
        System.out.println(string);
    }

    public static int getKeywordLength() {
        return "obfuscateReferencesInclude".length();
    }

    public static ParameterListStatement parseSingleInclude(String string, ScriptEnvironment scriptEnvironment1) throws DuckProtectException, IOException {
        BufferedReader bufferedReader = new BufferedReader(new StringReader(string));

        try {
            DuckProtectScriptParser duckprotectScriptParser = new DuckProtectScriptParser(bufferedReader);
            DuckProtectScriptSimpleNode duckprotectScriptSimpleNode = duckprotectScriptParser.SingleObfuscateReferencesIncludeInput();
            duckprotectScriptSimpleNode.execute(null, scriptEnvironment1);
            return ((ASTSingleObfuscateReferencesIncludeInput) duckprotectScriptSimpleNode).getParameterList();
        } catch (DuckProtectScriptParseException duckprotectScriptParseException) {
            throw new DuckProtectProcessingException(duckprotectScriptParseException.toString());
        } catch (DuckProtectScriptTokenMgrError duckprotectScriptTokenMgrError) {
            throw new DuckProtectProcessingException(duckprotectScriptTokenMgrError.toString());
        }
    }

    public static String formatIncludeStatement(List list1, int ba) {
        int bb = list1.size();
        if (bb > 0) {
            String string = DuckProtectStringUtils.pad("", 76, ba, 32);
            StringBuffer stringBuffer = new StringBuffer(100);
            stringBuffer.append(HiddenOptionFlags.LINE_SEPARATOR + DuckProtectStringUtils.pad("obfuscateReferencesInclude", 76, ba, 32));

            for (int i = 0; i < bb; i++) {
                Object object = list1.get(i);
                if (i > 0) {
                    stringBuffer.append(string);
                }

                stringBuffer.append(object.toString());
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
}
